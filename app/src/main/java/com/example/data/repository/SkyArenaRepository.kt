package com.example.data.repository

import android.content.Context
import com.example.data.catalog.MonsterCatalog
import com.example.data.local.OwnedMonsterEntity
import com.example.data.local.SavedTeamEntity
import com.example.data.local.SkyArenaDao
import com.example.data.local.UserPrefsEntity
import com.example.data.model.AppThemeMode
import com.example.data.model.OwnedMonsterInfo
import com.example.data.model.PvpMode
import com.example.data.model.TeamStrategy
import com.example.data.remote.SwarfarmSyncManager
import com.example.data.remote.toDomainMonster
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

class SkyArenaRepository(
  private val dao: SkyArenaDao,
  private val syncManager: SwarfarmSyncManager = SwarfarmSyncManager()
) {

  val cachedMonsters = dao.observeCachedMonsters().map { entities ->
    entities.map { it.toDomainMonster() }
  }

  val lastSyncTimestamp: Flow<Long?> = dao.observePrefs().map { prefs ->
    prefs.firstOrNull { it.key == KEY_LAST_SYNC }?.value?.toLongOrNull()
  }

  suspend fun getCachedMonsterCount(): Int = dao.getCachedMonsterCount()

  suspend fun seedFromBundledSnapshot(context: Context): Int {
    val entities = syncManager.loadBundledSeed(context)
    if (entities.isNotEmpty()) {
      dao.replaceCachedMonsters(entities)
    }
    return entities.size
  }

  suspend fun syncFromSwarfarm(
    onProgress: (fetched: Int, total: Int) -> Unit
  ): Result<Int> {
    val result = syncManager.fetchFullCatalog(onProgress)
    return result.map { entities ->
      dao.replaceCachedMonsters(entities)
      dao.setPref(UserPrefsEntity(KEY_LAST_SYNC, System.currentTimeMillis().toString()))
      entities.size
    }
  }

  val ownedMonstersMap: Flow<Map<String, OwnedMonsterInfo>> =
    dao.observeOwnedMonsters().map { list ->
      list.associate { entity ->
        entity.monsterId to OwnedMonsterInfo(
          monsterId = entity.monsterId,
          customSpeed = entity.customSpeed,
          customRuneSet = entity.customRuneSet,
          notes = entity.notes
        )
      }
    }

  val savedTeams: Flow<List<SavedTeamEntity>> = dao.observeSavedTeams()

  val skyTotemPercent: Flow<Int> = dao.observePrefs().map { prefs ->
    prefs.firstOrNull { it.key == KEY_TOTEM_SPD }?.value?.toIntOrNull()?.coerceIn(0, 15) ?: 15
  }

  val themeMode: Flow<AppThemeMode> = dao.observePrefs().map { prefs ->
    val raw = prefs.firstOrNull { it.key == KEY_THEME_MODE }?.value
    AppThemeMode.entries.firstOrNull { it.name == raw } ?: AppThemeMode.DARK
  }

  suspend fun toggleOwned(monsterId: String, currentlyOwned: Boolean) {
    if (currentlyOwned) {
      dao.removeOwnedMonster(monsterId)
    } else {
      dao.upsertOwnedMonster(OwnedMonsterEntity(monsterId = monsterId))
    }
  }

  suspend fun updateOwnedDetails(
    monsterId: String,
    customSpeed: Int?,
    customRuneSet: String,
    notes: String
  ) {
    dao.upsertOwnedMonster(
      OwnedMonsterEntity(
        monsterId = monsterId,
        customSpeed = customSpeed?.takeIf { it > 0 },
        customRuneSet = customRuneSet.trim(),
        notes = notes.trim()
      )
    )
  }

  suspend fun loadF2pStarterBox() {
    val entities = MonsterCatalog.f2pStarterBoxIds.map { OwnedMonsterEntity(monsterId = it) }
    dao.upsertOwnedMonsters(entities)
  }

  suspend fun clearOwnedBox() {
    dao.clearOwnedMonsters()
  }

  suspend fun saveTeam(
    id: Int = 0,
    name: String,
    mode: PvpMode,
    strategy: TeamStrategy,
    leaderId: String?,
    memberIds: List<String>,
    synergyScore: Int,
    notes: String = ""
  ): Long {
    return dao.upsertSavedTeam(
      SavedTeamEntity(
        id = id,
        name = name.trim().ifBlank { "${mode.shortName} ${strategy.label} Team" },
        modeName = mode.name,
        strategyName = strategy.name,
        leaderId = leaderId,
        memberIdsCsv = memberIds.joinToString(","),
        synergyScore = synergyScore,
        notes = notes.trim()
      )
    )
  }

  suspend fun deleteSavedTeam(id: Int) {
    dao.deleteSavedTeam(id)
  }

  suspend fun setSkyTotemPercent(percent: Int) {
    dao.setPref(UserPrefsEntity(KEY_TOTEM_SPD, percent.coerceIn(0, 15).toString()))
  }

  suspend fun setThemeMode(mode: AppThemeMode) {
    dao.setPref(UserPrefsEntity(KEY_THEME_MODE, mode.name))
  }

  suspend fun exportBackupJson(): String {
    val owned = dao.getOwnedMonstersOnce()
    val teams = dao.getSavedTeamsOnce()

    val root = JSONObject()
    root.put("version", 1)

    val ownedArray = JSONArray()
    owned.forEach { m ->
      ownedArray.put(
        JSONObject().apply {
          put("monsterId", m.monsterId)
          if (m.customSpeed != null) put("customSpeed", m.customSpeed)
          put("customRuneSet", m.customRuneSet)
          put("notes", m.notes)
        }
      )
    }
    root.put("ownedMonsters", ownedArray)

    val teamsArray = JSONArray()
    teams.forEach { t ->
      teamsArray.put(
        JSONObject().apply {
          put("name", t.name)
          put("modeName", t.modeName)
          put("strategyName", t.strategyName)
          if (t.leaderId != null) put("leaderId", t.leaderId)
          put("memberIdsCsv", t.memberIdsCsv)
          put("synergyScore", t.synergyScore)
          put("notes", t.notes)
        }
      )
    }
    root.put("savedTeams", teamsArray)
    return root.toString(2)
  }

  suspend fun importBackupJson(rawJson: String): Result<Pair<Int, Int>> = runCatching {
    val root = JSONObject(rawJson)
    val ownedList = mutableListOf<OwnedMonsterEntity>()
    val ownedArray = root.optJSONArray("ownedMonsters")
    if (ownedArray != null) {
      for (i in 0 until ownedArray.length()) {
        val obj = ownedArray.getJSONObject(i)
        val id = obj.optString("monsterId")
        if (MonsterCatalog.getById(id) != null) {
          ownedList.add(
            OwnedMonsterEntity(
              monsterId = id,
              customSpeed = if (obj.has("customSpeed")) obj.optInt("customSpeed").takeIf { it > 0 } else null,
              customRuneSet = obj.optString("customRuneSet", ""),
              notes = obj.optString("notes", "")
            )
          )
        }
      }
    }
    if (ownedList.isNotEmpty()) {
      dao.upsertOwnedMonsters(ownedList)
    }

    val teamList = mutableListOf<SavedTeamEntity>()
    val teamsArray = root.optJSONArray("savedTeams")
    if (teamsArray != null) {
      for (i in 0 until teamsArray.length()) {
        val obj = teamsArray.getJSONObject(i)
        val csv = obj.optString("memberIdsCsv")
        val validIds = csv.split(",").filter { MonsterCatalog.getById(it) != null }
        if (validIds.size in 3..4) {
          teamList.add(
            SavedTeamEntity(
              name = obj.optString("name", "Imported Team"),
              modeName = obj.optString("modeName", PvpMode.AO.name),
              strategyName = obj.optString("strategyName", TeamStrategy.AUTO.name),
              leaderId = obj.optString("leaderId").takeIf { it.isNotBlank() && MonsterCatalog.getById(it) != null },
              memberIdsCsv = validIds.joinToString(","),
              synergyScore = obj.optInt("synergyScore", 80).coerceIn(0, 100),
              notes = obj.optString("notes", "")
            )
          )
        }
      }
    }
    if (teamList.isNotEmpty()) {
      dao.upsertSavedTeams(teamList)
    }

    ownedList.size to teamList.size
  }

  companion object {
    private const val KEY_TOTEM_SPD = "sky_tribe_totem_spd"
    private const val KEY_THEME_MODE = "app_theme_mode"
    private const val KEY_LAST_SYNC = "swarfarm_last_sync_ms"
  }
}
