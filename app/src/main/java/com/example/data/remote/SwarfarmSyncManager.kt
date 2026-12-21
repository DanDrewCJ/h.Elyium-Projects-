package com.example.data.remote

import android.content.Context
import com.example.data.catalog.MonsterCatalog
import com.example.data.local.CachedMonsterEntity
import com.example.data.model.Element
import com.example.data.model.LeaderScope
import com.example.data.model.LeaderSkill
import com.example.data.model.LeaderStat
import com.example.data.model.Monster
import com.example.data.model.MonsterRole
import com.example.data.model.PvpMode
import com.example.data.model.SkillTag
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import kotlin.math.ceil

sealed interface CatalogSyncStatus {
  data object Idle : CatalogSyncStatus
  data class Syncing(val fetched: Int, val total: Int) : CatalogSyncStatus
  data class Synced(val count: Int, val timestampMs: Long) : CatalogSyncStatus
  data class Error(val message: String) : CatalogSyncStatus
}

class SwarfarmSyncManager(
  private val api: SwarfarmApiService = SwarfarmApiService.create()
) {

  private val curatedByKey: Map<String, Monster> by lazy {
    val map = mutableMapOf<String, Monster>()
    MonsterCatalog.curatedAll.forEach { m ->
      map[normalizeKey(m.name, m.element)] = m
    }
    // Safe aliases so known spelling/element quirks in the curated synergy sheet still attach
    // to the official Swarfarm monster record without creating duplicates.
    val curatedById = MonsterCatalog.curatedAll.associateBy { it.id }
    val aliases = listOf(
      Triple("ophelia", "Ophilia", Element.FIRE),
      Triple("water_twin_angels", "Ramael and Judiah", Element.WATER),
      Triple("asima", "Asima", Element.LIGHT),
      Triple("valantis", "Valantis", Element.LIGHT),
      Triple("giou", "Giou", Element.WIND),
      Triple("kashmir", "Kashmir", Element.WIND),
      Triple("ramagos_fire", "Malite", Element.WIND),
      Triple("fire_hacker", "7R1X", Element.FIRE),
      Triple("fire_twin_angels", "Tomoe", Element.FIRE),
      Triple("rob_wind", "ROBO-G92", Element.WIND),
      Triple("rob_dark", "ROBO-F29", Element.DARK)
    )
    aliases.forEach { (id, swName, swElem) ->
      curatedById[id]?.let { map[normalizeKey(swName, swElem)] = it }
    }
    map
  }

  /**
   * Loads the pre-bundled full Swarfarm v2 snapshot (1,110+ unique obtainable awakened/2A
   * Summoners War monsters with real family names, stats, leader skills, and official portrait
   * filenames) from app assets in milliseconds so the app NEVER launches missing hundreds of units.
   */
  suspend fun loadBundledSeed(context: Context): List<CachedMonsterEntity> = withContext(Dispatchers.IO) {
    val raw = context.assets.open(BUNDLED_ASSET_NAME).bufferedReader().use { it.readText() }
    val root = JSONObject(raw)
    val array = root.optJSONArray("m") ?: JSONArray()
    val result = ArrayList<CachedMonsterEntity>(array.length())

    for (i in 0 until array.length()) {
      val obj = array.optJSONObject(i) ?: continue
      val swId = obj.optInt("i", -1)
      val name = obj.optString("n", "").trim()
      if (swId <= 0 || name.isBlank()) continue

      val element = parseElement(obj.optString("e", "")) ?: continue
      val family = obj.optString("f", "").trim().ifBlank {
        obj.optString("ar", "Monster").trim().ifBlank { "Monster" }
      }
      val archetype = obj.optString("ar", "Support").trim()
      val natStars = obj.optInt("ns", 3).coerceIn(2, 5)
      val awakenLevel = obj.optInt("aw", 1)
      val is2A = awakenLevel >= 2
      val fusionFood = obj.optInt("fu", 0) == 1
      val hp = obj.optInt("hp", 9500).coerceAtLeast(3000)
      val atk = obj.optInt("ak", 600).coerceAtLeast(200)
      val def = obj.optInt("df", 550).coerceAtLeast(200)
      val spd = obj.optInt("sp", 100).coerceAtLeast(80)
      val rawImg = obj.optString("im", "").takeIf { it.isNotBlank() && it != "null" }
      val imageUrl = rawImg?.let { "${SwarfarmApiService.MONSTER_IMAGE_BASE}${it.removePrefix("monsters/")}" }

      val leaderObj = obj.optJSONObject("ls")
      val parsedLeader = leaderObj?.let {
        parseLeaderSkillRaw(
          attrRaw = it.optString("a", ""),
          amount = it.optInt("v", 0),
          areaRaw = it.optString("s", "")
        )
      }

      result.add(
        buildEntity(
          swarfarmId = swId,
          rawName = name,
          familyName = family,
          element = element,
          archetype = archetype,
          naturalStars = natStars,
          is2A = is2A,
          fusionFood = fusionFood,
          spd = spd,
          hp = hp,
          atk = atk,
          def = def,
          parsedLeader = parsedLeader,
          imageUrl = imageUrl
        )
      )
    }
    result
  }

  /**
   * Downloads the full obtainable Summoners War monster catalog from Swarfarm's public REST API
   * (no login, no Google services, no API key) using parallel page batches with retry, resolves
   * real unawakened family names via the `awakens_from` chain, merges curated PvP synergy data
   * with official monster portraits, and keeps 2A forms when 1A/2A share the same name + element.
   */
  suspend fun fetchFullCatalog(
    onProgress: (fetched: Int, total: Int) -> Unit
  ): Result<List<CachedMonsterEntity>> = withContext(Dispatchers.IO) {
    runCatching {
      val semaphore = Semaphore(4)

      suspend fun fetchJsonWithRetry(fetcher: suspend () -> String): JSONObject {
        var lastError: Throwable? = null
        repeat(3) { attempt ->
          try {
            return JSONObject(fetcher())
          } catch (t: Throwable) {
            lastError = t
            if (attempt < 2) delay(350L * (attempt + 1))
          }
        }
        throw lastError ?: IllegalStateException("Failed to fetch Swarfarm page")
      }

      suspend fun fetchAllPagesForAwaken(awakenLevel: Int, onChunk: (Int, Int) -> Unit): List<JSONObject> {
        val first = fetchJsonWithRetry {
          api.getMonstersPageByAwaken(obtainable = true, awakenLevel = awakenLevel, page = 1)
            .use { it.string() }
        }
        val total = first.optInt("count", 0)
        val firstResults = first.optJSONArray("results") ?: JSONArray()
        val pageSize = firstResults.length().coerceAtLeast(1)
        val totalPages = if (total > 0) ceil(total.toDouble() / pageSize).toInt() else 1

        val collected = ArrayList<JSONObject>(total.coerceAtLeast(firstResults.length()))
        for (i in 0 until firstResults.length()) {
          firstResults.optJSONObject(i)?.let { collected.add(it) }
        }
        onChunk(firstResults.length(), total)

        if (totalPages > 1) {
          val rest = coroutineScope {
            (2..totalPages).map { pageNum ->
              async {
                semaphore.withPermit {
                  val json = fetchJsonWithRetry {
                    api.getMonstersPageByAwaken(obtainable = true, awakenLevel = awakenLevel, page = pageNum)
                      .use { it.string() }
                  }
                  val arr = json.optJSONArray("results") ?: JSONArray()
                  val list = ArrayList<JSONObject>(arr.length())
                  for (i in 0 until arr.length()) {
                    arr.optJSONObject(i)?.let { list.add(it) }
                  }
                  onChunk(list.size, 0)
                  list
                }
              }
            }.awaitAll()
          }
          rest.forEach { collected.addAll(it) }
        }
        return collected
      }

      var fetchedCount = 0
      var estimatedTotal = 0
      val lock = Any()
      val reportProgress: (Int, Int) -> Unit = { delta, knownTotal ->
        val (snapFetched, snapTotal) = synchronized(lock) {
          fetchedCount += delta
          if (knownTotal > 0) {
            estimatedTotal += knownTotal
          }
          fetchedCount to maxOf(estimatedTotal, fetchedCount)
        }
        onProgress(snapFetched, snapTotal)
      }

      // Fetch unawakened (for family names), awakened, and 2A concurrently
      val (unawakened, awakened, secondAwakened) = coroutineScope {
        val d0 = async { fetchAllPagesForAwaken(0) { delta, tot -> reportProgress(delta, tot) } }
        val d1 = async { fetchAllPagesForAwaken(1) { delta, tot -> reportProgress(delta, tot) } }
        val d2 = async { fetchAllPagesForAwaken(2) { delta, tot -> reportProgress(delta, tot) } }
        Triple(d0.await(), d1.await(), d2.await())
      }

      // Build awakens_from chain for true family names (e.g. Belladeon -> Inugami, Zaiross -> Dragon)
      val allRaw = ArrayList<JSONObject>(unawakened.size + awakened.size + secondAwakened.size)
      allRaw.addAll(unawakened)
      allRaw.addAll(awakened)
      allRaw.addAll(secondAwakened)

      val idToName = HashMap<Int, String>(allRaw.size)
      val idToParent = HashMap<Int, Int>(allRaw.size)
      allRaw.forEach { obj ->
        val id = obj.optInt("id", -1)
        if (id > 0) {
          idToName[id] = obj.optString("name", "").trim()
          val parent = obj.optInt("awakens_from", -1)
          if (parent > 0) idToParent[id] = parent
        }
      }

      fun resolveFamily(obj: JSONObject, archetype: String): String {
        var cur = obj.optInt("awakens_from", -1)
        val seen = HashSet<Int>(4)
        var family = ""
        while (cur > 0 && seen.add(cur)) {
          val nm = idToName[cur].orEmpty()
          if (nm.isNotBlank()) family = nm
          cur = idToParent[cur] ?: -1
        }
        return family.ifBlank { archetype.ifBlank { "Monster" } }
      }

      // Deduplicate by (element, normalizedName), always keeping highest awaken_level (2A > 1A > 0A)
      val dedup = LinkedHashMap<String, Pair<Int, CachedMonsterEntity>>(1200)
      allRaw.forEach { obj ->
        val swId = obj.optInt("id", -1)
        val rawName = obj.optString("name", "").trim()
        if (swId <= 0 || rawName.isBlank()) return@forEach

        val archetype = obj.optString("archetype", "").trim()
        if (archetype.equals("Material", ignoreCase = true)) return@forEach
        if (!obj.optBoolean("obtainable", true)) return@forEach

        val canAwaken = obj.optBoolean("can_awaken", true)
        val awakenLevel = obj.optInt("awaken_level", 0)
        val naturalStars = obj.optInt("natural_stars", obj.optInt("base_stars", 3)).coerceIn(1, 6)
        val baseStars = obj.optInt("base_stars", naturalStars).coerceIn(1, 6)

        if (awakenLevel == 0 && canAwaken) return@forEach
        if (naturalStars < 2 && baseStars < 2) return@forEach

        val element = parseElement(obj.optString("element", "")) ?: return@forEach
        val is2A = awakenLevel >= 2

        val rawImage = obj.optString("image_filename", "").takeIf { it.isNotBlank() && it != "null" }
        val imageUrl = rawImage?.let {
          val clean = it.removePrefix("monsters/")
          "${SwarfarmApiService.MONSTER_IMAGE_BASE}$clean"
        }

        val entity = buildEntity(
          swarfarmId = swId,
          rawName = rawName,
          familyName = resolveFamily(obj, archetype),
          element = element,
          archetype = archetype,
          naturalStars = naturalStars.coerceIn(2, 5),
          is2A = is2A,
          fusionFood = obj.optBoolean("fusion_food", false),
          spd = obj.optInt("speed", 100).coerceAtLeast(80),
          hp = obj.optInt("max_lvl_hp", obj.optInt("base_hp", 9500)).coerceAtLeast(3000),
          atk = obj.optInt("max_lvl_attack", obj.optInt("base_attack", 600)).coerceAtLeast(200),
          def = obj.optInt("max_lvl_defense", obj.optInt("base_defense", 550)).coerceAtLeast(200),
          parsedLeader = parseLeaderSkill(obj.optJSONObject("leader_skill")),
          imageUrl = imageUrl
        )

        val dedupKey = normalizeKey(rawName, element)
        val prev = dedup[dedupKey]
        if (prev == null || awakenLevel > prev.first || (awakenLevel == prev.first && swId > prev.second.swarfarmId)) {
          dedup[dedupKey] = awakenLevel to entity
        }
      }

      if (dedup.isEmpty()) {
        error("Swarfarm returned an empty monster list")
      }

      dedup.values.map { it.second }
    }
  }

  private fun buildEntity(
    swarfarmId: Int,
    rawName: String,
    familyName: String,
    element: Element,
    archetype: String,
    naturalStars: Int,
    is2A: Boolean,
    fusionFood: Boolean,
    spd: Int,
    hp: Int,
    atk: Int,
    def: Int,
    parsedLeader: LeaderSkill?,
    imageUrl: String?
  ): CachedMonsterEntity {
    val lookupKey = normalizeKey(rawName, element)
    val curated = curatedByKey[lookupKey]

    if (curated != null) {
      return CachedMonsterEntity(
        id = curated.id,
        swarfarmId = swarfarmId,
        name = rawName.let { if (is2A && !it.contains("2A")) "$it (2A)" else it },
        family = familyName.ifBlank { curated.family },
        elementName = element.name,
        stars = naturalStars,
        isSecondAwakened = curated.isSecondAwakened || is2A,
        isF2p = curated.isF2p || fusionFood,
        baseSpd = spd,
        baseHp = hp,
        baseAtk = atk,
        baseDef = def,
        primaryRoleName = curated.primaryRole.name,
        secondaryRoleName = curated.secondaryRole?.name,
        tagsCsv = curated.tags.joinToString(",") { it.name },
        leaderStatName = (parsedLeader?.stat ?: curated.leaderSkill?.stat)?.name,
        leaderPercent = parsedLeader?.percent ?: curated.leaderSkill?.percent,
        leaderScopeName = (parsedLeader?.scope ?: curated.leaderSkill?.scope)?.name,
        recommendedRunes = curated.recommendedRunes,
        mainStats = curated.mainStats,
        turnPriority = curated.turnPriority,
        boostPercent = curated.boostPercent,
        strongModesCsv = curated.strongModes.joinToString(",") { it.name },
        synergyIdsCsv = curated.synergyIds.joinToString(","),
        counterIdsCsv = curated.counterIds.joinToString(","),
        summary = curated.summary,
        pvpTier = curated.pvpTier,
        imageUrl = imageUrl ?: curated.imageUrl
      )
    }

    val (primaryRole, secondaryRole, tags, runes, mainStats, turnPrio) = inferFromArchetype(
      archetype = archetype,
      spd = spd,
      hp = hp,
      def = def,
      leaderSkill = parsedLeader
    )

    val displayName = if (is2A && !rawName.contains("2A")) "$rawName (2A)" else rawName
    val slugId = "sw_${swarfarmId}"
    val strongModes = buildSet {
      add(PvpMode.SIEGE_3V3)
      add(PvpMode.WGB)
      if (naturalStars <= 4) add(PvpMode.SIEGE_4STAR)
      if (naturalStars >= 5) {
        add(PvpMode.AO)
        add(PvpMode.RTA)
      }
    }
    val inferredTier = when {
      naturalStars >= 5 && is2A -> 4
      naturalStars >= 5 -> 3
      is2A -> 3
      naturalStars == 4 -> 2
      else -> 1
    }

    val summary = buildString {
      append("${element.displayName} $naturalStars★")
      if (is2A) append(" (2A)")
      append(" $familyName • Lv.40 Stats: $hp HP / $atk ATK / $def DEF / $spd SPD.")
      if (parsedLeader != null) append(" Leader: ${parsedLeader.formatted()}.")
    }

    return CachedMonsterEntity(
      id = slugId,
      swarfarmId = swarfarmId,
      name = displayName,
      family = familyName,
      elementName = element.name,
      stars = naturalStars,
      isSecondAwakened = is2A,
      isF2p = fusionFood || naturalStars <= 3,
      baseSpd = spd,
      baseHp = hp,
      baseAtk = atk,
      baseDef = def,
      primaryRoleName = primaryRole.name,
      secondaryRoleName = secondaryRole?.name,
      tagsCsv = tags.joinToString(",") { it.name },
      leaderStatName = parsedLeader?.stat?.name,
      leaderPercent = parsedLeader?.percent,
      leaderScopeName = parsedLeader?.scope?.name,
      recommendedRunes = runes,
      mainStats = mainStats,
      turnPriority = turnPrio,
      boostPercent = 0,
      strongModesCsv = strongModes.joinToString(",") { it.name },
      synergyIdsCsv = "",
      counterIdsCsv = "",
      summary = summary,
      pvpTier = inferredTier,
      imageUrl = imageUrl
    )
  }

  private fun parseElement(raw: String): Element? = when (raw.trim().lowercase()) {
    "fire" -> Element.FIRE
    "water" -> Element.WATER
    "wind" -> Element.WIND
    "light" -> Element.LIGHT
    "dark" -> Element.DARK
    else -> null
  }

  private fun parseLeaderSkill(ls: JSONObject?): LeaderSkill? {
    if (ls == null) return null
    return parseLeaderSkillRaw(
      attrRaw = ls.optString("attribute", ""),
      amount = ls.optInt("amount", 0),
      areaRaw = ls.optString("area", "")
    )
  }

  private fun parseLeaderSkillRaw(attrRaw: String, amount: Int, areaRaw: String): LeaderSkill? {
    if (amount <= 0) return null
    val attr = attrRaw.lowercase()
    val stat = when {
      "speed" in attr || attr == "spd" -> LeaderStat.SPD
      "hp" in attr -> LeaderStat.HP
      "attack" in attr || attr == "atk" -> LeaderStat.ATK
      "defense" in attr || attr == "def" -> LeaderStat.DEF
      "crit" in attr -> LeaderStat.CR
      "resist" in attr -> LeaderStat.RES
      "accur" in attr -> LeaderStat.ACC
      else -> return null
    }
    val area = areaRaw.lowercase()
    val scope = when {
      "arena" in area -> LeaderScope.ARENA
      "guild" in area -> LeaderScope.GUILD
      "general" in area || "all" in area -> LeaderScope.ALL
      else -> return null
    }
    return LeaderSkill(stat, amount, scope)
  }

  private data class InferredKit(
    val primary: MonsterRole,
    val secondary: MonsterRole?,
    val tags: Set<SkillTag>,
    val runes: String,
    val mainStats: String,
    val turnPriority: Int
  )

  private fun inferFromArchetype(
    archetype: String,
    spd: Int,
    hp: Int,
    def: Int,
    leaderSkill: LeaderSkill?
  ): InferredKit {
    return when (archetype.lowercase()) {
      "attack" -> {
        val isFast = spd >= 106
        InferredKit(
          primary = if (isFast) MonsterRole.SNIPER else MonsterRole.CLEAVE_DD,
          secondary = null,
          tags = buildSet {
            add(SkillTag.THREAT)
            if (isFast) add(SkillTag.SPD_SCALE)
          },
          runes = if (isFast) "Swift / Blade" else "Rage / Will",
          mainStats = if (isFast) "SPD / CD / ATK" else "ATK / CD / ATK",
          turnPriority = 3
        )
      }
      "defense" -> InferredKit(
        primary = MonsterRole.BRUISER,
        secondary = MonsterRole.ANTI_CLEAVE,
        tags = setOf(SkillTag.DEF_SCALE, SkillTag.SUSTAIN),
        runes = "Violent / Will",
        mainStats = "SPD / DEF / HP",
        turnPriority = 3
      )
      "hp" -> InferredKit(
        primary = MonsterRole.BRUISER,
        secondary = MonsterRole.SUPPORT,
        tags = setOf(SkillTag.HP_SCALE, SkillTag.SUSTAIN),
        runes = "Violent / Will",
        mainStats = "SPD / HP / HP",
        turnPriority = 3
      )
      else -> InferredKit(
        primary = MonsterRole.SUPPORT,
        secondary = if (leaderSkill?.stat == LeaderStat.SPD || spd >= 108) MonsterRole.BOOSTER else MonsterRole.HEALER,
        tags = buildSet {
          add(SkillTag.SUSTAIN)
          if (hp > def * 14) add(SkillTag.HP_SCALE)
        },
        runes = if (spd >= 106) "Swift / Will" else "Violent / Will",
        mainStats = "SPD / HP / HP",
        turnPriority = if (spd >= 106) 1 else 2
      )
    }
  }

  private fun normalizeKey(name: String, element: Element): String {
    val clean = name
      .replace("(2A)", "")
      .replace(Regex("[^a-zA-Z0-9]"), "")
      .lowercase()
    return "${element.name}_$clean"
  }

  companion object {
    const val BUNDLED_ASSET_NAME = "swarfarm_catalog.json"
  }
}

fun CachedMonsterEntity.toDomainMonster(): Monster {
  val elem = Element.entries.firstOrNull { it.name == elementName } ?: Element.FIRE
  val primary = MonsterRole.entries.firstOrNull { it.name == primaryRoleName } ?: MonsterRole.BRUISER
  val secondary = secondaryRoleName?.let { n -> MonsterRole.entries.firstOrNull { it.name == n } }
  val tags = tagsCsv.split(",")
    .filter { it.isNotBlank() }
    .mapNotNull { n -> SkillTag.entries.firstOrNull { it.name == n } }
    .toSet()
  val modes = strongModesCsv.split(",")
    .filter { it.isNotBlank() }
    .mapNotNull { n -> PvpMode.entries.firstOrNull { it.name == n } }
    .toSet()
  val leader = if (leaderStatName != null && leaderPercent != null && leaderScopeName != null) {
    val st = LeaderStat.entries.firstOrNull { it.name == leaderStatName }
    val sc = LeaderScope.entries.firstOrNull { it.name == leaderScopeName }
    if (st != null && sc != null) LeaderSkill(st, leaderPercent, sc) else null
  } else null

  return Monster(
    id = id,
    name = name,
    family = family,
    element = elem,
    stars = stars,
    isSecondAwakened = isSecondAwakened,
    isF2p = isF2p,
    baseSpd = baseSpd,
    baseHp = baseHp,
    baseAtk = baseAtk,
    baseDef = baseDef,
    primaryRole = primary,
    secondaryRole = secondary,
    tags = tags,
    leaderSkill = leader,
    recommendedRunes = recommendedRunes,
    mainStats = mainStats,
    turnPriority = turnPriority,
    boostPercent = boostPercent,
    strongModes = modes,
    synergyIds = synergyIdsCsv.split(",").filter { it.isNotBlank() }.toSet(),
    counterIds = counterIdsCsv.split(",").filter { it.isNotBlank() }.toSet(),
    summary = summary,
    pvpTier = pvpTier,
    imageUrl = imageUrl,
    swarfarmId = swarfarmId,
    isFromLiveApi = true
  )
}
