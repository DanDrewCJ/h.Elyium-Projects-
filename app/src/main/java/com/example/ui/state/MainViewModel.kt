package com.example.ui.state

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.catalog.MonsterCatalog
import com.example.data.local.SavedTeamEntity
import com.example.data.local.SkyArenaDatabase
import com.example.data.model.AppThemeMode
import com.example.data.model.Element
import com.example.data.model.Monster
import com.example.data.model.MonsterRole
import com.example.data.model.OwnedMonsterInfo
import com.example.data.model.PvpMode
import com.example.data.model.TeamStrategy
import com.example.data.model.TeamSuggestion
import com.example.data.remote.CatalogSyncStatus
import com.example.data.repository.SkyArenaRepository
import com.example.domain.TeamOptimizer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class BuilderUiState(
  val mode: PvpMode = PvpMode.AO,
  val strategy: TeamStrategy = TeamStrategy.AUTO,
  val useOwnedOnly: Boolean = false,
  val preferOwned: Boolean = true,
  val lockedMonsterIds: Set<String> = emptySet(),
  val currentMembers: List<Monster> = emptyList(),
  val enemyThreatIds: List<String> = emptyList(),
  val activeEvaluation: TeamSuggestion? = null,
  val suggestions: List<TeamSuggestion> = emptyList(),
  val activeSuggestionIndex: Int = 0,
  val isOptimizing: Boolean = false,
  val emptyPoolMessage: String? = null
)

data class BoxFilterState(
  val query: String = "",
  val element: Element? = null,
  val starFilter: Int? = null, // 5, 4, 3 (3 includes 2★/3★/2A)
  val role: MonsterRole? = null,
  val ownedOnly: Boolean = false,
  val f2pOnly: Boolean = false
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

  private val repository = SkyArenaRepository(
    SkyArenaDatabase.getInstance(application).skyArenaDao()
  )

  val ownedMap: StateFlow<Map<String, OwnedMonsterInfo>> = repository.ownedMonstersMap
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

  val savedTeams: StateFlow<List<SavedTeamEntity>> = repository.savedTeams
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val skyTotemPercent: StateFlow<Int> = repository.skyTotemPercent
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 15)

  val themeMode: StateFlow<AppThemeMode> = repository.themeMode
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), AppThemeMode.DARK)

  private val _builderState = MutableStateFlow(BuilderUiState())
  val builderState: StateFlow<BuilderUiState> = _builderState.asStateFlow()

  private val _boxFilter = MutableStateFlow(BoxFilterState())
  val boxFilter: StateFlow<BoxFilterState> = _boxFilter.asStateFlow()

  private val _allMonsters = MutableStateFlow(MonsterCatalog.all)
  val allMonsters: StateFlow<List<Monster>> = _allMonsters.asStateFlow()

  private val _syncStatus = MutableStateFlow<CatalogSyncStatus>(CatalogSyncStatus.Idle)
  val syncStatus: StateFlow<CatalogSyncStatus> = _syncStatus.asStateFlow()

  val lastSyncMs: StateFlow<Long?> = repository.lastSyncTimestamp
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

  private val _statusMessage = MutableStateFlow<String?>(null)
  val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

  val filteredMonsters: StateFlow<List<Monster>> = combine(_allMonsters, _boxFilter, ownedMap) { catalog, filter, owned ->
    val q = filter.query.trim().lowercase()
    catalog.filter { m ->
      (filter.element == null || m.element == filter.element) &&
        (filter.starFilter == null || when (filter.starFilter) {
          3 -> m.stars <= 3
          else -> m.stars == filter.starFilter
        }) &&
        (filter.role == null || filter.role in m.allRoles) &&
        (!filter.ownedOnly || owned.containsKey(m.id)) &&
        (!filter.f2pOnly || m.isF2p) &&
        (q.isEmpty() ||
          m.name.lowercase().contains(q) ||
          m.family.lowercase().contains(q) ||
          m.element.displayName.lowercase().contains(q) ||
          m.primaryRole.label.lowercase().contains(q) ||
          m.tags.any { it.label.lowercase().contains(q) } ||
          m.summary.lowercase().contains(q))
    }
  }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), MonsterCatalog.all)

  private var initializedFromDb = false
  private var latestOwned: Map<String, OwnedMonsterInfo> = emptyMap()

  init {
    // Frame 1 immediately shows optimized teams from the pre-seeded catalog
    runOptimizer()

    // Observe Room cache of the full live Swarfarm monster catalog
    viewModelScope.launch {
      repository.cachedMonsters.collect { cached ->
        if (cached.isNotEmpty()) {
          MonsterCatalog.updateLiveCatalog(cached)
          _allMonsters.value = MonsterCatalog.all
          if (_syncStatus.value is CatalogSyncStatus.Idle) {
            _syncStatus.value = CatalogSyncStatus.Synced(MonsterCatalog.all.size, System.currentTimeMillis())
          }
          refreshActiveEvaluation()
        }
      }
    }

    // Ensure all 1,110+ real Summoners War monsters are present immediately on Frame 1
    // (even before network finishes), then refresh live from Swarfarm API in the background.
    viewModelScope.launch {
      val cachedCount = repository.getCachedMonsterCount()
      if (cachedCount < 1000) {
        runCatching { repository.seedFromBundledSnapshot(application) }
      }
      syncLiveCatalog(silent = true)
    }

    // Collect directly from Room so first emission reflects real persisted box (not StateFlow empty initialValue)
    viewModelScope.launch {
      repository.ownedMonstersMap.collect { owned ->
        latestOwned = owned
        if (!initializedFromDb) {
          initializedFromDb = true
          if (owned.size >= _builderState.value.mode.teamSize) {
            _builderState.update { it.copy(useOwnedOnly = true) }
            runOptimizer()
          }
        } else if (_builderState.value.useOwnedOnly) {
          runOptimizer()
        } else {
          refreshActiveEvaluation()
        }
      }
    }
  }

  fun syncLiveCatalog(silent: Boolean = false) {
    if (_syncStatus.value is CatalogSyncStatus.Syncing) return
    _syncStatus.value = CatalogSyncStatus.Syncing(0, 0)
    viewModelScope.launch {
      val result = repository.syncFromSwarfarm { fetched, total ->
        _syncStatus.value = CatalogSyncStatus.Syncing(fetched, total)
      }
      result
        .onSuccess { count ->
          _syncStatus.value = CatalogSyncStatus.Synced(count, System.currentTimeMillis())
          if (!silent) {
            _statusMessage.value = "Synced $count live monsters from Swarfarm!"
          }
        }
        .onFailure { err ->
          val msg = err.localizedMessage?.takeIf { it.isNotBlank() } ?: "Could not reach Swarfarm API"
          _syncStatus.value = CatalogSyncStatus.Error(msg)
          if (!silent) {
            _statusMessage.value = "Live sync failed — using cached roster"
          }
        }
    }
  }

  fun buildFromMyBox() {
    val owned = latestOwned.ifEmpty { ownedMap.value }
    val ownedCount = owned.size
    val needed = _builderState.value.mode.teamSize
    _builderState.update {
      it.copy(
        useOwnedOnly = true,
        lockedMonsterIds = it.lockedMonsterIds.filter { id -> owned.containsKey(id) }.toSet()
      )
    }
    if (ownedCount < needed) {
      _statusMessage.value = "Selected $ownedCount/$needed — pick ${needed - ownedCount} more monster${if (needed - ownedCount > 1) "s" else ""} for ${_builderState.value.mode.shortName}."
    } else {
      _statusMessage.value = "Built optimal teams from your $ownedCount selected monsters!"
    }
    runOptimizer()
  }

  fun consumeStatusMessage() {
    _statusMessage.value = null
  }

  fun postMessage(msg: String) {
    _statusMessage.value = msg
  }

  // ==================== BUILDER ACTIONS ====================

  fun selectMode(mode: PvpMode) {
    _builderState.update { state ->
      val trimmedLocks = state.lockedMonsterIds
        .mapNotNull { MonsterCatalog.getById(it) }
        .filter { it.stars <= mode.maxStars }
        .take(mode.teamSize)
        .mapTo(mutableSetOf()) { it.id }

      val trimmedThreats = state.enemyThreatIds.take(mode.teamSize)
      state.copy(
        mode = mode,
        lockedMonsterIds = trimmedLocks,
        enemyThreatIds = trimmedThreats
      )
    }
    runOptimizer()
  }

  fun selectStrategy(strategy: TeamStrategy) {
    _builderState.update { it.copy(strategy = strategy) }
    runOptimizer()
  }

  fun toggleUseOwnedOnly(useOwned: Boolean) {
    val ownedCount = ownedMap.value.size
    val needed = _builderState.value.mode.teamSize
    _builderState.update { it.copy(useOwnedOnly = useOwned) }
    if (useOwned && ownedCount < needed) {
      _statusMessage.value = "Add at least $needed monsters in the Monsters tab (or load F2P Core in Tools) to build from your box."
    }
    runOptimizer()
  }

  fun toggleLockMonster(monsterId: String) {
    _builderState.update { state ->
      val next = if (monsterId in state.lockedMonsterIds) {
        state.lockedMonsterIds - monsterId
      } else {
        if (state.lockedMonsterIds.size >= state.mode.teamSize) state.lockedMonsterIds
        else state.lockedMonsterIds + monsterId
      }
      state.copy(lockedMonsterIds = next)
    }
  }

  fun lockAndBuildAround(monster: Monster) {
    val targetMode = _builderState.value.mode.let { current ->
      if (monster.stars <= current.maxStars) current else PvpMode.SIEGE_3V3
    }
    _builderState.update {
      it.copy(
        mode = targetMode,
        lockedMonsterIds = setOf(monster.id),
        strategy = TeamStrategy.AUTO
      )
    }
    runOptimizer()
    _statusMessage.value = "Locked ${monster.name} — generated best ${targetMode.shortName} comps!"
  }

  fun setMemberInSlot(slotIndex: Int, monster: Monster) {
    val state = _builderState.value
    val list = state.currentMembers.toMutableList()
    if (list.any { it.id == monster.id && list.indexOf(it) != slotIndex }) {
      return
    }
    if (slotIndex in list.indices) {
      list[slotIndex] = monster
    } else if (list.size < state.mode.teamSize) {
      list.add(monster)
    }
    val nextLocks = state.lockedMonsterIds + monster.id
    val eval = TeamOptimizer.evaluateTeam(
      members = list,
      mode = state.mode,
      requestedStrategy = state.strategy,
      enemyThreats = MonsterCatalog.getByIds(state.enemyThreatIds),
      ownedMap = ownedMap.value,
      totemSpdPercent = skyTotemPercent.value
    )
    _builderState.update {
      it.copy(
        currentMembers = list,
        lockedMonsterIds = nextLocks.filter { id -> list.any { m -> m.id == id } }.toSet(),
        activeEvaluation = eval
      )
    }
  }

  fun toggleEnemyThreat(threatId: String) {
    _builderState.update { state ->
      val next = if (threatId in state.enemyThreatIds) {
        state.enemyThreatIds - threatId
      } else {
        (state.enemyThreatIds + threatId).takeLast(state.mode.teamSize)
      }
      state.copy(enemyThreatIds = next)
    }
    runOptimizer()
  }

  fun clearEnemyThreats() {
    if (_builderState.value.enemyThreatIds.isEmpty()) return
    _builderState.update { it.copy(enemyThreatIds = emptyList()) }
    runOptimizer()
  }

  fun clearLocks() {
    _builderState.update { it.copy(lockedMonsterIds = emptySet()) }
    runOptimizer()
  }

  fun runOptimizer() {
    val snap = _builderState.value
    val owned = latestOwned.ifEmpty { ownedMap.value }
    val totem = skyTotemPercent.value

    _builderState.update { it.copy(isOptimizing = true, emptyPoolMessage = null) }
    viewModelScope.launch {
      val results = withContext(Dispatchers.Default) {
        TeamOptimizer.generateSuggestions(
          mode = snap.mode,
          strategy = snap.strategy,
          lockedIds = snap.lockedMonsterIds.toList(),
          enemyThreatIds = snap.enemyThreatIds,
          ownedMap = owned,
          useOwnedOnly = snap.useOwnedOnly,
          preferOwned = snap.preferOwned,
          totemSpdPercent = totem,
          maxResults = 6
        )
      }

      if (results.isEmpty()) {
        val eligibleCount = MonsterCatalog.all.count {
          it.stars <= snap.mode.maxStars && (!snap.useOwnedOnly || owned.containsKey(it.id))
        }
        val msg = if (snap.useOwnedOnly) {
          "Your box has $eligibleCount eligible ${if (snap.mode == PvpMode.SIEGE_4STAR) "4★-or-lower " else ""}monsters — need ${snap.mode.teamSize}."
        } else {
          "Not enough eligible monsters for this filter."
        }
        _builderState.update {
          it.copy(
            isOptimizing = false,
            suggestions = emptyList(),
            emptyPoolMessage = msg
          )
        }
      } else {
        val best = results.first()
        _builderState.update {
          it.copy(
            isOptimizing = false,
            suggestions = results,
            activeSuggestionIndex = 0,
            currentMembers = best.members,
            activeEvaluation = best,
            emptyPoolMessage = null
          )
        }
      }
    }
  }

  fun cycleNextSuggestion() {
    val state = _builderState.value
    if (state.suggestions.isEmpty()) {
      runOptimizer()
      return
    }
    val nextIdx = (state.activeSuggestionIndex + 1) % state.suggestions.size
    val picked = state.suggestions[nextIdx]
    _builderState.update {
      it.copy(
        activeSuggestionIndex = nextIdx,
        currentMembers = picked.members,
        activeEvaluation = picked
      )
    }
  }

  fun loadSuggestion(suggestion: TeamSuggestion, index: Int) {
    _builderState.update {
      it.copy(
        activeSuggestionIndex = index,
        currentMembers = suggestion.members,
        activeEvaluation = suggestion,
        lockedMonsterIds = it.lockedMonsterIds.filter { id -> suggestion.members.any { m -> m.id == id } }.toSet()
      )
    }
  }

  fun loadSavedTeamIntoBuilder(saved: SavedTeamEntity) {
    val mode = PvpMode.entries.firstOrNull { it.name == saved.modeName } ?: PvpMode.AO
    val strategy = TeamStrategy.entries.firstOrNull { it.name == saved.strategyName } ?: TeamStrategy.AUTO
    val members = MonsterCatalog.getByIds(saved.memberIdsCsv.split(","))
    if (members.isEmpty()) return
    val eval = TeamOptimizer.evaluateTeam(
      members = members,
      mode = mode,
      requestedStrategy = strategy,
      enemyThreats = emptyList(),
      ownedMap = ownedMap.value,
      totemSpdPercent = skyTotemPercent.value
    )
    _builderState.update {
      it.copy(
        mode = mode,
        strategy = strategy,
        currentMembers = members,
        lockedMonsterIds = members.mapTo(mutableSetOf()) { m -> m.id },
        activeEvaluation = eval,
        enemyThreatIds = emptyList()
      )
    }
    _statusMessage.value = "Loaded \"${saved.name}\" into Builder"
  }

  fun getReplacementsForSlot(slotIndex: Int): List<Monster> {
    val s = _builderState.value
    return TeamOptimizer.suggestReplacementsForSlot(
      currentMembers = s.currentMembers,
      slotIndex = slotIndex,
      mode = s.mode,
      strategy = s.strategy,
      ownedMap = ownedMap.value,
      useOwnedOnly = s.useOwnedOnly
    )
  }

  // ==================== BOX ACTIONS ====================

  fun updateBoxQuery(q: String) = _boxFilter.update { it.copy(query = q) }
  fun setBoxElement(e: Element?) = _boxFilter.update { it.copy(element = if (it.element == e) null else e) }
  fun setBoxStars(stars: Int?) = _boxFilter.update { it.copy(starFilter = if (it.starFilter == stars) null else stars) }
  fun setBoxRole(r: MonsterRole?) = _boxFilter.update { it.copy(role = if (it.role == r) null else r) }
  fun toggleBoxOwnedOnly() = _boxFilter.update { it.copy(ownedOnly = !it.ownedOnly) }
  fun toggleBoxF2pOnly() = _boxFilter.update { it.copy(f2pOnly = !it.f2pOnly) }
  fun resetBoxFilters() { _boxFilter.value = BoxFilterState() }

  fun toggleMonsterOwned(monsterId: String) {
    val isOwned = (latestOwned.ifEmpty { ownedMap.value }).containsKey(monsterId)
    viewModelScope.launch {
      repository.toggleOwned(monsterId, isOwned)
    }
  }

  fun saveMonsterCustomInfo(monsterId: String, speedText: String, runeSet: String, notes: String) {
    val parsedSpd = speedText.trim().toIntOrNull()?.takeIf { it in 50..420 }
    viewModelScope.launch {
      repository.updateOwnedDetails(monsterId, parsedSpd, runeSet, notes)
      _statusMessage.value = "Saved local rune notes"
      refreshActiveEvaluation()
    }
  }

  fun loadF2pStarterBox() {
    viewModelScope.launch {
      repository.loadF2pStarterBox()
      _statusMessage.value = "Added ${MonsterCatalog.f2pStarterBoxIds.size} F2P & core PvP monsters to your box!"
      refreshActiveEvaluation()
    }
  }

  fun clearOwnedBox() {
    viewModelScope.launch {
      repository.clearOwnedBox()
      if (_builderState.value.useOwnedOnly) {
        _builderState.update { it.copy(useOwnedOnly = false) }
      }
      _statusMessage.value = "Cleared your local monster box"
      runOptimizer()
    }
  }

  // ==================== SAVED TEAM ACTIONS ====================

  fun saveCurrentTeam(customName: String, notes: String) {
    val eval = _builderState.value.activeEvaluation ?: return
    viewModelScope.launch {
      repository.saveTeam(
        name = customName.ifBlank { eval.title },
        mode = eval.mode,
        strategy = eval.archetype,
        leaderId = eval.leader?.id,
        memberIds = eval.members.map { it.id },
        synergyScore = eval.score,
        notes = notes
      )
      _statusMessage.value = "Saved \"${customName.ifBlank { eval.title }}\" locally"
    }
  }

  fun updateSavedTeam(team: SavedTeamEntity, newName: String, newNotes: String) {
    viewModelScope.launch {
      val mode = PvpMode.entries.firstOrNull { it.name == team.modeName } ?: PvpMode.AO
      val strategy = TeamStrategy.entries.firstOrNull { it.name == team.strategyName } ?: TeamStrategy.AUTO
      repository.saveTeam(
        id = team.id,
        name = newName,
        mode = mode,
        strategy = strategy,
        leaderId = team.leaderId,
        memberIds = team.memberIdsCsv.split(",").filter { it.isNotBlank() },
        synergyScore = team.synergyScore,
        notes = newNotes
      )
      _statusMessage.value = "Updated team"
    }
  }

  fun deleteSavedTeam(id: Int) {
    viewModelScope.launch {
      repository.deleteSavedTeam(id)
      _statusMessage.value = "Deleted team"
    }
  }

  // ==================== PREFS / BACKUP ====================

  fun setSkyTotemPercent(percent: Int) {
    viewModelScope.launch {
      repository.setSkyTotemPercent(percent)
      refreshActiveEvaluation(totemOverride = percent)
    }
  }

  fun setThemeMode(mode: AppThemeMode) {
    viewModelScope.launch {
      repository.setThemeMode(mode)
    }
  }

  suspend fun exportJson(): String = repository.exportBackupJson()

  fun importJson(raw: String) {
    viewModelScope.launch {
      repository.importBackupJson(raw)
        .onSuccess { (mCount, tCount) ->
          _statusMessage.value = "Imported $mCount monsters and $tCount teams"
          refreshActiveEvaluation()
        }
        .onFailure {
          _statusMessage.value = "Invalid JSON backup format"
        }
    }
  }

  private fun refreshActiveEvaluation(totemOverride: Int? = null) {
    val state = _builderState.value
    if (state.currentMembers.isEmpty()) return
    val totem = totemOverride ?: skyTotemPercent.value
    val eval = TeamOptimizer.evaluateTeam(
      members = state.currentMembers,
      mode = state.mode,
      requestedStrategy = state.strategy,
      enemyThreats = MonsterCatalog.getByIds(state.enemyThreatIds),
      ownedMap = latestOwned.ifEmpty { ownedMap.value },
      totemSpdPercent = totem
    )
    _builderState.update { it.copy(activeEvaluation = eval) }
  }
}
