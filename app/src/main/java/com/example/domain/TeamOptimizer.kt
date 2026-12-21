package com.example.domain

import com.example.data.catalog.MonsterCatalog
import com.example.data.model.CoverageItem
import com.example.data.model.Element
import com.example.data.model.LeaderStat
import com.example.data.model.Monster
import com.example.data.model.MonsterRole
import com.example.data.model.OwnedMonsterInfo
import com.example.data.model.PvpMode
import com.example.data.model.SkillTag
import com.example.data.model.TeamStrategy
import com.example.data.model.TeamSuggestion
import com.example.data.model.TurnOrderEntry
import kotlin.math.roundToInt

object TeamOptimizer {

  private val PASSIVE_THREAT_IDS = setOf(
    "camilla", "byungchul", "leo", "juno", "ragdoll", "kinki", "molly",
    "perna", "laika", "miho_2a", "feng_yan", "douglas", "nana", "abellio",
    "vanessa", "triana", "tian_lang", "artamiel", "haegang", "josephine",
    "veromos", "antares", "tractor", "windy", "kiki"
  )

  /**
   * Computes up to [maxResults] diverse, high-synergy PvP teams honoring locked monsters,
   * content mode constraints, strategy preference, owned box toggle, and enemy counter-picks.
   */
  fun generateSuggestions(
    mode: PvpMode,
    strategy: TeamStrategy,
    lockedIds: List<String>,
    enemyThreatIds: List<String>,
    ownedMap: Map<String, OwnedMonsterInfo>,
    useOwnedOnly: Boolean,
    preferOwned: Boolean,
    totemSpdPercent: Int,
    maxResults: Int = 5
  ): List<TeamSuggestion> {
    val size = mode.teamSize
    val locked = MonsterCatalog.getByIds(lockedIds).distinctBy { it.id }.take(size)
    val threats = MonsterCatalog.getByIds(enemyThreatIds).distinctBy { it.id }

    val basePool = MonsterCatalog.all.filter { monster ->
      monster.stars <= mode.maxStars &&
        (!useOwnedOnly || ownedMap.containsKey(monster.id)) &&
        locked.none { it.id == monster.id }
    }

    if (locked.size == size) {
      return listOf(
        evaluateTeam(
          members = locked,
          mode = mode,
          requestedStrategy = strategy,
          enemyThreats = threats,
          ownedMap = ownedMap,
          totemSpdPercent = totemSpdPercent
        )
      )
    }

    val remaining = size - locked.size
    if (basePool.size < remaining) {
      return emptyList()
    }

    // Pre-rank candidates so beam/combinatorial search stays ultra fast (<20ms) and high quality
    val rankedCandidates = basePool
      .map { candidate ->
        candidate to scoreSingleCandidate(
          candidate = candidate,
          mode = mode,
          strategy = strategy,
          locked = locked,
          threats = threats,
          owned = ownedMap.containsKey(candidate.id),
          preferOwned = preferOwned
        )
      }
      .sortedByDescending { it.second }
      .take(if (remaining >= 3) 26 else 36)
      .map { it.first }

    // Smart greedy-beam expansion to discover top synergy combos across diverse archetypes
    val strategiesToSearch = if (strategy == TeamStrategy.AUTO) {
      listOf(
        TeamStrategy.CLEAVE,
        TeamStrategy.BRUISER,
        TeamStrategy.CONTROL,
        TeamStrategy.ANTI_CLEAVE,
        TeamStrategy.BOMB
      )
    } else {
      listOf(strategy)
    }

    val evaluated = mutableListOf<TeamSuggestion>()
    val seenKeys = mutableSetOf<String>()

    for (arch in strategiesToSearch) {
      val archSeeds = buildArchSeeds(rankedCandidates, locked, arch, mode, threats, ownedMap, preferOwned)
      var beams: List<List<Monster>> = if (locked.isNotEmpty()) {
        listOf(locked)
      } else {
        archSeeds.take(6).map { listOf(it) }
      }

      while (beams.isNotEmpty() && beams.first().size < size) {
        val nextBeams = mutableListOf<Pair<List<Monster>, Double>>()
        val stepSeen = mutableSetOf<String>()

        for (partial in beams) {
          val partialIds = partial.mapTo(mutableSetOf()) { it.id }
          for (cand in archSeeds) {
            if (cand.id in partialIds) continue
            val next = partial + cand
            val key = next.map { it.id }.sorted().joinToString("|")
            if (!stepSeen.add(key)) continue
            val quick = quickTeamScore(next, mode, arch, threats, ownedMap, preferOwned)
            nextBeams.add(next to quick)
          }
        }

        val beamWidth = if (strategiesToSearch.size > 1) 10 else 22
        beams = nextBeams
          .sortedByDescending { it.second }
          .take(beamWidth)
          .map { it.first }
      }

      for (team in beams) {
        val key = team.map { it.id }.sorted().joinToString("|")
        if (seenKeys.add(key)) {
          evaluated.add(
            evaluateTeam(
              members = team,
              mode = mode,
              requestedStrategy = arch,
              enemyThreats = threats,
              ownedMap = ownedMap,
              totemSpdPercent = totemSpdPercent
            )
          )
        }
      }
    }

    // Pick diverse top teams (avoid returning 5 teams that are 75% identical)
    val sorted = evaluated.sortedWith(
      compareByDescending<TeamSuggestion> { it.score }
        .thenByDescending { if (preferOwned) it.ownedCount else 0 }
    )

    val picked = mutableListOf<TeamSuggestion>()
    for (candidate in sorted) {
      if (picked.size >= maxResults) break
      val candIds = candidate.members.mapTo(mutableSetOf()) { it.id }
      val maxOverlap = if (locked.size >= size - 1) size - 1 else size - 2
      val tooSimilar = picked.any { existing ->
        val overlap = existing.members.count { it.id in candIds }
        overlap > maxOverlap.coerceAtLeast(locked.size)
      }
      if (!tooSimilar || picked.size < 2 && sorted.size <= maxResults) {
        picked.add(candidate)
      }
    }
    // Backfill if strict diversity left fewer than requested
    for (candidate in sorted) {
      if (picked.size >= maxResults) break
      if (picked.none { it.id == candidate.id }) {
        picked.add(candidate)
      }
    }

    return picked.sortedByDescending { it.score }
  }

  /**
   * Evaluates any concrete team (saved, user-edited, or optimizer-generated) and builds
   * full synergy metrics, coverage matrix, weakness warnings, counter notes, and speed tuning.
   */
  fun evaluateTeam(
    members: List<Monster>,
    mode: PvpMode,
    requestedStrategy: TeamStrategy,
    enemyThreats: List<Monster>,
    ownedMap: Map<String, OwnedMonsterInfo>,
    totemSpdPercent: Int
  ): TeamSuggestion {
    val distinct = members.distinctBy { it.id }
    val leader = pickBestLeader(distinct, mode, requestedStrategy)
    val resolvedStrategy = if (requestedStrategy == TeamStrategy.AUTO) {
      inferArchetype(distinct)
    } else {
      requestedStrategy
    }

    val allTags = distinct.flatMapTo(mutableSetOf()) { it.tags }
    val allRoles = distinct.flatMapTo(mutableSetOf()) { it.allRoles }
    val memberIds = distinct.mapTo(mutableSetOf()) { it.id }

    var rawScore = 50.0

    // Base quality + mode fit
    val avgTier = distinct.map { it.pvpTier }.average()
    rawScore += (avgTier - 3.0) * 8.5

    val modeFitCount = distinct.count { mode in it.strongModes }
    rawScore += modeFitCount * 2.5

    // Leader Skill bonus
    val leaderBonus = leader?.leaderSkill?.takeIf { it.appliesTo(mode) }
    if (leaderBonus != null) {
      rawScore += when (leaderBonus.stat) {
        LeaderStat.SPD -> when {
          leaderBonus.percent >= 33 -> 11.0
          leaderBonus.percent >= 24 -> 9.0
          else -> 6.0
        }
        LeaderStat.HP, LeaderStat.DEF -> if (resolvedStrategy == TeamStrategy.BRUISER || resolvedStrategy == TeamStrategy.ANTI_CLEAVE) 8.5 else 5.0
        LeaderStat.ATK -> if (resolvedStrategy == TeamStrategy.CLEAVE || resolvedStrategy == TeamStrategy.BOMB) 7.5 else 4.0
        else -> 3.5
      }
    } else {
      rawScore -= 5.0
    }

    // Explicit synergy graph pairs
    var pairHits = 0
    for (m in distinct) {
      pairHits += m.synergyIds.count { it in memberIds }
    }
    rawScore += (pairHits * 2.6).coerceAtMost(18.0)

    // Archetype coverage checks
    val hasStrip = SkillTag.STRIP in allTags
    val hasBoost = SkillTag.ATB_BOOST in allTags || MonsterRole.BOOSTER in allRoles
    val hasDefBreak = SkillTag.DEF_BREAK in allTags
    val hasAtkBuff = SkillTag.ATK_BUFF in allTags
    val hasIgnoreDef = SkillTag.IGNORE_DEF in allTags
    val hasCleanse = SkillTag.CLEANSE in allTags
    val hasImmunity = SkillTag.IMMUNITY in allTags
    val hasHeal = SkillTag.HEAL in allTags || SkillTag.SUSTAIN in allTags
    val hasRevive = SkillTag.REVIVE in allTags
    val hasCc = allTags.any { it in setOf(SkillTag.STUN, SkillTag.FREEZE, SkillTag.SLEEP, SkillTag.PROVOKE, SkillTag.SILENCE, SkillTag.RESET) }
    val hasBomb = SkillTag.BOMB in allTags
    val hasDot = SkillTag.DOT in allTags
    val hasAntiCleave = MonsterRole.ANTI_CLEAVE in allRoles || SkillTag.ANTI_CLEAVE in allTags || SkillTag.PASSIVE_CUT in allTags
    val hasDamageDealer = allRoles.any {
      it in setOf(MonsterRole.CLEAVE_DD, MonsterRole.SNIPER, MonsterRole.BRUISER, MonsterRole.BOMBER)
    }

    val isLeoTeam = "leo" in memberIds
    val isBolverkTeam = "bolverk" in memberIds
    val isIgnoreDefCleave = hasIgnoreDef && (hasAtkBuff || SkillTag.DEF_BUFF in allTags)

    when (resolvedStrategy) {
      TeamStrategy.CLEAVE -> {
        if (hasBoost || isLeoTeam) rawScore += 6.0 else rawScore -= 6.0
        if (hasStrip || isIgnoreDefCleave) rawScore += 6.0 else rawScore -= 7.0
        if (hasDefBreak || isIgnoreDefCleave) rawScore += 6.0 else rawScore -= 6.0
        if (hasAtkBuff) rawScore += 4.5
        if (hasDamageDealer) rawScore += 5.0 else rawScore -= 10.0
      }
      TeamStrategy.BRUISER -> {
        if (hasHeal) rawScore += 6.0 else rawScore -= 6.0
        if (hasCleanse || hasImmunity) rawScore += 6.0 else rawScore -= 5.0
        if (hasDefBreak || hasIgnoreDef || isBolverkTeam || hasDot) rawScore += 5.5
        if (distinct.count { it.primaryRole == MonsterRole.BRUISER || it.secondaryRole == MonsterRole.BRUISER } >= 2) {
          rawScore += 5.0
        }
        if (hasRevive || SkillTag.DMG_REDUCE in allTags) rawScore += 4.0
      }
      TeamStrategy.CONTROL -> {
        if (hasStrip) rawScore += 7.0 else rawScore -= 8.0
        if (hasCc) rawScore += 7.0 else rawScore -= 7.0
        if (SkillTag.ATB_REDUCE in allTags || SkillTag.RESET in allTags) rawScore += 5.5
        if (hasBoost || leaderBonus?.stat == LeaderStat.SPD) rawScore += 4.0
      }
      TeamStrategy.BOMB -> {
        val bombCount = distinct.count { SkillTag.BOMB in it.tags }
        rawScore += bombCount * 7.0
        if (hasStrip) rawScore += 6.5 else rawScore -= 8.0
        if (hasAtkBuff) rawScore += 5.5 else rawScore -= 4.0
        if ("seara" in memberIds) rawScore += 6.0
        if (bombCount == 0) rawScore -= 14.0
      }
      TeamStrategy.ANTI_CLEAVE -> {
        if (hasAntiCleave) rawScore += 7.5 else rawScore -= 6.0
        if (hasHeal || hasCleanse) rawScore += 5.0
        if (hasRevive || SkillTag.DMG_REDUCE in allTags) rawScore += 5.0
        if (leaderBonus?.stat in setOf(LeaderStat.HP, LeaderStat.DEF, LeaderStat.SPD)) rawScore += 4.0
      }
      TeamStrategy.AUTO -> Unit
    }

    // Elemental diversity check (reward balanced elements, slight penalty for 3+ same element on defense)
    val elementCounts = distinct.groupingBy { it.element }.eachCount()
    val maxSameElement = elementCounts.values.maxOrNull() ?: 1
    if (mode.isDefense && maxSameElement >= 3) {
      rawScore -= 5.0
    } else if (elementCounts.size >= 3) {
      rawScore += 2.5
    }

    // Counter-pick evaluation against selected enemy threats
    val counterNotes = mutableListOf<String>()
    if (enemyThreats.isNotEmpty()) {
      for (threat in enemyThreats) {
        val explicitCounters = distinct.filter { threat.id in it.counterIds }
        if (explicitCounters.isNotEmpty()) {
          rawScore += (explicitCounters.size * 5.0).coerceAtMost(10.0)
          counterNotes.add("${explicitCounters.joinToString { it.name }} counters ${threat.name}")
        }
        if (threat.id in PASSIVE_THREAT_IDS && SkillTag.OBLIVION in allTags) {
          rawScore += 4.0
          counterNotes.add("Oblivion disables ${threat.name}'s passive")
        }
        if (SkillTag.REVIVE in threat.tags && SkillTag.ANTI_REVIVE in allTags) {
          rawScore += 4.5
          counterNotes.add("Anti-Revive blocks ${threat.name}")
        }
        if (SkillTag.IMMUNITY in threat.tags && hasStrip) {
          rawScore += 2.5
        }
        if ((SkillTag.HEAL in threat.tags || threat.id == "camilla" || threat.id == "byungchul") && SkillTag.DESTROY in allTags) {
          rawScore += 3.0
          counterNotes.add("Destroy cuts ${threat.name}'s sustain")
        }
      }
    }

    // Strengths & Warnings
    val strengths = mutableListOf<String>()
    val warnings = mutableListOf<String>()

    if (leaderBonus != null) {
      strengths.add("${leader?.name} brings ${leaderBonus.formatted()}")
    } else {
      warnings.add("No active ${mode.shortName} Leader Skill in this comp")
    }
    if (isLeoTeam) {
      strengths.add("Leo neutralizes enemy speed advantage")
    }
    if (hasStrip && hasDefBreak) {
      strengths.add("Strip + DEF Break combo handles Will runes")
    } else if (hasStrip && (hasCc || hasBomb)) {
      strengths.add("Strip opens clean CC / Bomb landing window")
    } else if (isIgnoreDefCleave) {
      strengths.add("Ignore DEF bypasses DEF break & high armor")
    }
    if (hasCleanse && hasImmunity) {
      strengths.add("Cleanse + Immunity keeps core protected")
    }
    if (hasRevive) {
      strengths.add("Revive safety net punishes single-target snipes")
    }
    if (pairHits >= 4) {
      strengths.add("High direct synergy across ${pairHits / 2}+ unit pairings")
    }

    if (!hasStrip && !isIgnoreDefCleave && !isBolverkTeam && resolvedStrategy != TeamStrategy.ANTI_CLEAVE) {
      warnings.add("No stripper — watch out for Will/Immunity defenses")
    }
    if (!hasCleanse && !hasImmunity && (resolvedStrategy == TeamStrategy.BRUISER || resolvedStrategy == TeamStrategy.ANTI_CLEAVE)) {
      warnings.add("Low debuff protection — vulnerable to CC/DOT comps")
    }
    if (!hasDamageDealer) {
      warnings.add("Low kill pressure — battles may stall out")
    }
    if (mode.isDefense && maxSameElement >= 3) {
      warnings.add("Heavy single-element stacking invites easy elemental baits")
    }
    if (enemyThreats.any { it.id == "leo" } && distinct.any { SkillTag.SPD_SCALE in it.tags }) {
      warnings.add("Enemy Leo weakens your SPD-scaling damage dealers")
    }
    if (enemyThreats.any { it.id == "haegang" } && hasStrip && !hasIgnoreDef) {
      warnings.add("Enemy Haegang may cut in after your AoE strip")
    }

    val coverage = listOf(
      CoverageItem("Strip", hasStrip, isCritical = resolvedStrategy in setOf(TeamStrategy.CONTROL, TeamStrategy.BOMB)),
      CoverageItem("ATB Boost", hasBoost || isLeoTeam),
      CoverageItem("DEF Break", hasDefBreak),
      CoverageItem("ATK Buff", hasAtkBuff),
      CoverageItem("Immunity", hasImmunity),
      CoverageItem("Cleanse", hasCleanse),
      CoverageItem("Sustain", hasHeal),
      CoverageItem("Threat", hasDamageDealer, isCritical = true)
    )

    val turnOrder = computeTurnOrder(
      members = distinct,
      leader = leader,
      mode = mode,
      totemSpdPercent = totemSpdPercent,
      ownedMap = ownedMap
    )

    // Flag user custom speed mismatches
    turnOrder.firstOrNull { it.speedWarning != null }?.let {
      warnings.add("Speed tune alert: ${it.monster.name} ${it.speedWarning}")
    }

    val finalScore = rawScore.roundToInt().coerceIn(40, 99)
    val ownedCount = distinct.count { ownedMap.containsKey(it.id) }
    val title = buildTeamTitle(distinct, resolvedStrategy, leader)

    return TeamSuggestion(
      id = distinct.map { it.id }.sorted().joinToString("_"),
      title = title,
      archetype = resolvedStrategy,
      mode = mode,
      members = distinct,
      leader = leader,
      score = finalScore,
      ownedCount = ownedCount,
      coverage = coverage,
      strengths = strengths.distinct().take(4),
      warnings = warnings.distinct().take(4),
      turnOrder = turnOrder,
      counterNotes = counterNotes.distinct().take(4)
    )
  }

  /**
   * Calculates realistic turn-order sequence and recommended minimum rune speeds
   * using active SPD leader bonus + Sky Tribe Totem % + primary booster ATB push %.
   */
  fun computeTurnOrder(
    members: List<Monster>,
    leader: Monster?,
    mode: PvpMode,
    totemSpdPercent: Int,
    ownedMap: Map<String, OwnedMonsterInfo>
  ): List<TurnOrderEntry> {
    if (members.isEmpty()) return emptyList()

    val hasLeo = members.any { it.id == "leo" }
    val spdLeadPercent = leader?.leaderSkill
      ?.takeIf { it.stat == LeaderStat.SPD && it.appliesTo(mode) }
      ?.percent ?: 0

    val ordered = members.sortedWith(
      compareBy<Monster> { it.turnPriority }
        .thenByDescending { it.boostPercent }
        .thenByDescending { it.baseSpd }
    )

    val opener = ordered.first()
    val openerInfo = ownedMap[opener.id]
    val openerTotalSpd = openerInfo?.customSpeed ?: when (mode) {
      PvpMode.AO, PvpMode.AD, PvpMode.RTA -> (opener.baseSpd + 185).coerceAtLeast(280)
      else -> (opener.baseSpd + 165).coerceAtLeast(260)
    }

    val openerBonusPct = (totemSpdPercent + spdLeadPercent) / 100.0
    val openerEffectiveSpd = openerTotalSpd + opener.baseSpd * openerBonusPct

    // Check if team has an ATB booster in turn 1
    val primaryBoostPct = if (opener.boostPercent in 15..50) opener.boostPercent else 0
    val pushMultiplier = if (primaryBoostPct > 0) (1.0 - primaryBoostPct / 100.0) else 0.88

    return ordered.mapIndexed { idx, monster ->
      val userSpd = ownedMap[monster.id]?.customSpeed
      val bonusPct = (totemSpdPercent + spdLeadPercent) / 100.0
      val rawTarget = if (hasLeo && monster.id != "leo") {
        // Leo teams still like fast booster, others can run zero SPD
        if (idx == 0 && monster.boostPercent > 0) {
          openerTotalSpd
        } else {
          monster.baseSpd + 15
        }
      } else if (idx == 0) {
        openerTotalSpd
      } else {
        val ratioStep = pushMultiplier - ((idx - 1) * 0.04)
        val requiredEffective = openerEffectiveSpd * ratioStep.coerceAtLeast(0.68)
        val neededShown = (requiredEffective - monster.baseSpd * bonusPct).roundToInt()
        neededShown.coerceAtLeast(monster.baseSpd + 20)
      }

      val roleTag = when (idx) {
        0 -> if (hasLeo && monster.id == "leo") "Turn 1 (Passive)" else "Opener"
        1 -> "Follow-Up"
        2 -> if (ordered.size == 3) "Finisher / Anchor" else "Setup / Core"
        else -> "Finisher / Anchor"
      }

      val speedWarning = when {
        userSpd == null -> null
        hasLeo && monster.id != "leo" -> null
        idx > 0 && userSpd < rawTarget - 5 -> "is ${rawTarget - userSpd} SPD slow (may get cut)"
        else -> null
      }

      TurnOrderEntry(
        order = idx + 1,
        monster = monster,
        roleTag = roleTag,
        recommendedMinSpd = rawTarget,
        userCustomSpd = userSpd,
        speedWarning = speedWarning
      )
    }
  }

  /**
   * Returns top replacement candidates when a user taps a specific team slot.
   */
  fun suggestReplacementsForSlot(
    currentMembers: List<Monster>,
    slotIndex: Int,
    mode: PvpMode,
    strategy: TeamStrategy,
    ownedMap: Map<String, OwnedMonsterInfo>,
    useOwnedOnly: Boolean
  ): List<Monster> {
    val others = currentMembers.filterIndexed { i, _ -> i != slotIndex }
    val otherIds = others.mapTo(mutableSetOf()) { it.id }

    return MonsterCatalog.all
      .filter { monster ->
        monster.stars <= mode.maxStars &&
          monster.id !in otherIds &&
          (!useOwnedOnly || ownedMap.containsKey(monster.id))
      }
      .sortedByDescending { candidate ->
        scoreSingleCandidate(
          candidate = candidate,
          mode = mode,
          strategy = strategy,
          locked = others,
          threats = emptyList(),
          owned = ownedMap.containsKey(candidate.id),
          preferOwned = true
        )
      }
      .take(15)
  }

  fun pickBestLeader(members: List<Monster>, mode: PvpMode, strategy: TeamStrategy): Monster? {
    return members
      .filter { it.leaderSkill?.appliesTo(mode) == true }
      .maxByOrNull { m ->
        val lead = m.leaderSkill!!
        val statWeight = when (lead.stat) {
          LeaderStat.SPD -> 100
          LeaderStat.HP -> if (strategy == TeamStrategy.BRUISER || strategy == TeamStrategy.ANTI_CLEAVE) 85 else 55
          LeaderStat.DEF -> if (strategy == TeamStrategy.BRUISER || strategy == TeamStrategy.ANTI_CLEAVE) 78 else 50
          LeaderStat.ATK -> if (strategy == TeamStrategy.CLEAVE || strategy == TeamStrategy.BOMB) 80 else 48
          LeaderStat.CR -> 45
          LeaderStat.RES -> 40
          LeaderStat.ACC -> 38
        }
        statWeight + lead.percent
      }
  }

  fun inferArchetype(members: List<Monster>): TeamStrategy {
    val tags = members.flatMapTo(mutableSetOf()) { it.tags }
    val roles = members.flatMapTo(mutableSetOf()) { it.allRoles }
    return when {
      SkillTag.BOMB in tags -> TeamStrategy.BOMB
      members.count { it.primaryRole == MonsterRole.ANTI_CLEAVE } >= 2 -> TeamStrategy.ANTI_CLEAVE
      (SkillTag.ATB_BOOST in tags || MonsterRole.BOOSTER in roles) &&
        (MonsterRole.CLEAVE_DD in roles || MonsterRole.SNIPER in roles) &&
        (SkillTag.DEF_BREAK in tags || SkillTag.IGNORE_DEF in tags) -> TeamStrategy.CLEAVE
      SkillTag.STRIP in tags && tags.any { it in setOf(SkillTag.RESET, SkillTag.ATB_REDUCE, SkillTag.STUN, SkillTag.FREEZE, SkillTag.SLEEP) } -> TeamStrategy.CONTROL
      else -> TeamStrategy.BRUISER
    }
  }

  private fun buildTeamTitle(members: List<Monster>, arch: TeamStrategy, leader: Monster?): String {
    val memberIds = members.mapTo(mutableSetOf()) { it.id }
    return when {
      "tractor" in memberIds && "windy" in memberIds -> "Tractor / Windy Siege Core"
      "martina" in memberIds && "shaina" in memberIds -> "Shaina / Martina Twin Lock"
      "leo" in memberIds && "lucifer" in memberIds -> "Leo / Lucifer Instant Cleave"
      "leo" in memberIds && "feng_yan" in memberIds -> "Leo / Feng Yan Unfair Bruiser"
      "bolverk" in memberIds && "mo_long" in memberIds -> "Mo Long / Bolverk True-DMG"
      "seara" in memberIds && ("giana" in memberIds || "liebli" in memberIds || "john" in memberIds) -> "Seara Bomb Detonation"
      "tiana" in memberIds && "galleon" in memberIds -> "Tiana / Galleon Cleave"
      "imesety" in memberIds && "copper" in memberIds -> "Imesety / Copper DEF Snipe"
      leader != null -> "${leader.name} ${arch.label}"
      else -> "${members.firstOrNull()?.name ?: "Custom"} ${arch.label}"
    }
  }

  private fun buildArchSeeds(
    pool: List<Monster>,
    locked: List<Monster>,
    arch: TeamStrategy,
    mode: PvpMode,
    threats: List<Monster>,
    ownedMap: Map<String, OwnedMonsterInfo>,
    preferOwned: Boolean
  ): List<Monster> {
    return pool
      .sortedByDescending {
        scoreSingleCandidate(it, mode, arch, locked, threats, ownedMap.containsKey(it.id), preferOwned)
      }
      .take(22)
  }

  private fun scoreSingleCandidate(
    candidate: Monster,
    mode: PvpMode,
    strategy: TeamStrategy,
    locked: List<Monster>,
    threats: List<Monster>,
    owned: Boolean,
    preferOwned: Boolean
  ): Double {
    var s = candidate.pvpTier * 6.0
    if (mode in candidate.strongModes) s += 8.0
    if (preferOwned && owned) s += 3.0

    val lead = candidate.leaderSkill
    if (lead != null && lead.appliesTo(mode) && lead.stat == LeaderStat.SPD) {
      s += 7.0
    }

    when (strategy) {
      TeamStrategy.CLEAVE -> {
        if (candidate.primaryRole in setOf(MonsterRole.STRIPPER, MonsterRole.BOOSTER, MonsterRole.CLEAVE_DD, MonsterRole.DEF_BREAK)) s += 9.0
        if (SkillTag.IGNORE_DEF in candidate.tags) s += 5.0
      }
      TeamStrategy.BRUISER -> {
        if (candidate.primaryRole in setOf(MonsterRole.BRUISER, MonsterRole.HEALER, MonsterRole.SUPPORT, MonsterRole.REVIVER)) s += 8.5
        if (SkillTag.CLEANSE in candidate.tags || SkillTag.IMMUNITY in candidate.tags || SkillTag.HEAL in candidate.tags) s += 4.5
      }
      TeamStrategy.CONTROL -> {
        if (candidate.primaryRole in setOf(MonsterRole.STRIPPER, MonsterRole.CONTROL)) s += 10.0
        if (SkillTag.RESET in candidate.tags || SkillTag.ATB_REDUCE in candidate.tags) s += 6.0
      }
      TeamStrategy.BOMB -> {
        if (SkillTag.BOMB in candidate.tags) s += 18.0
        if (candidate.primaryRole == MonsterRole.STRIPPER || SkillTag.ATK_BUFF in candidate.tags) s += 9.0
      }
      TeamStrategy.ANTI_CLEAVE -> {
        if (candidate.primaryRole == MonsterRole.ANTI_CLEAVE || SkillTag.ANTI_CLEAVE in candidate.tags) s += 12.0
        if (SkillTag.REVIVE in candidate.tags || SkillTag.PASSIVE_CUT in candidate.tags) s += 6.0
      }
      TeamStrategy.AUTO -> Unit
    }

    // Synergy with locked units
    for (lock in locked) {
      if (candidate.id in lock.synergyIds || lock.id in candidate.synergyIds) {
        s += 14.0
      }
    }

    // Counter value against threats
    for (threat in threats) {
      if (threat.id in candidate.counterIds) s += 12.0
      if (threat.id in PASSIVE_THREAT_IDS && SkillTag.OBLIVION in candidate.tags) s += 9.0
      if (SkillTag.REVIVE in threat.tags && SkillTag.ANTI_REVIVE in candidate.tags) s += 10.0
      if (candidate.element.beats(threat.element)) s += 2.0
    }

    return s
  }

  private fun quickTeamScore(
    team: List<Monster>,
    mode: PvpMode,
    arch: TeamStrategy,
    threats: List<Monster>,
    ownedMap: Map<String, OwnedMonsterInfo>,
    preferOwned: Boolean
  ): Double {
    val ids = team.mapTo(mutableSetOf()) { it.id }
    val tags = team.flatMapTo(mutableSetOf()) { it.tags }
    var s = team.sumOf { it.pvpTier * 5.0 + if (mode in it.strongModes) 4.0 else 0.0 }
    for (m in team) {
      s += m.synergyIds.count { it in ids } * 9.0
      if (preferOwned && ownedMap.containsKey(m.id)) s += 1.5
      for (t in threats) {
        if (t.id in m.counterIds) s += 6.0
      }
    }
    if (pickBestLeader(team, mode, arch)?.leaderSkill?.stat == LeaderStat.SPD) s += 9.0
    if (SkillTag.STRIP in tags) s += 6.0
    if (SkillTag.DEF_BREAK in tags || SkillTag.IGNORE_DEF in tags) s += 6.0
    if (SkillTag.ATB_BOOST in tags) s += 5.0
    if (arch == TeamStrategy.BRUISER || arch == TeamStrategy.ANTI_CLEAVE) {
      if (SkillTag.HEAL in tags) s += 6.0
      if (SkillTag.IMMUNITY in tags || SkillTag.CLEANSE in tags) s += 6.0
    }
    if (arch == TeamStrategy.BOMB && SkillTag.BOMB in tags) s += 14.0
    if (arch == TeamStrategy.CONTROL && (SkillTag.RESET in tags || SkillTag.STUN in tags || SkillTag.FREEZE in tags)) s += 7.0
    return s
  }
}
