package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmarks
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.screens.BuildScreen
import com.example.ui.screens.MonsterBoxScreen
import com.example.ui.screens.SavedTeamsScreen
import com.example.ui.screens.ToolsScreen
import com.example.ui.state.MainViewModel
import com.example.ui.theme.SkyArenaLabTheme

object AppRoutes {
  const val BUILD = "build"
  const val MONSTERS = "monsters"
  const val SAVED = "saved"
  const val TOOLS = "tools"
}

private data class NavTab(
  val route: String,
  val label: String,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val testTag: String
)

private val NAV_TABS = listOf(
  NavTab(AppRoutes.BUILD, "Build", Icons.Rounded.AutoAwesome, Icons.Outlined.AutoAwesome, "nav_build"),
  NavTab(AppRoutes.MONSTERS, "Monsters", Icons.Rounded.GridView, Icons.Outlined.GridView, "nav_monsters"),
  NavTab(AppRoutes.SAVED, "Saved", Icons.Rounded.Bookmarks, Icons.Outlined.Bookmarks, "nav_saved"),
  NavTab(AppRoutes.TOOLS, "Tools", Icons.Rounded.Build, Icons.Outlined.Build, "nav_tools")
)

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      SkyArenaApp()
    }
  }
}

@Composable
fun SkyArenaApp(vm: MainViewModel = viewModel()) {
  val themeMode by vm.themeMode.collectAsStateWithLifecycle()
  val builderState by vm.builderState.collectAsStateWithLifecycle()
  val ownedMap by vm.ownedMap.collectAsStateWithLifecycle()
  val filteredMonsters by vm.filteredMonsters.collectAsStateWithLifecycle()
  val boxFilter by vm.boxFilter.collectAsStateWithLifecycle()
  val savedTeams by vm.savedTeams.collectAsStateWithLifecycle()
  val totemSpd by vm.skyTotemPercent.collectAsStateWithLifecycle()
  val allMonsters by vm.allMonsters.collectAsStateWithLifecycle()
  val syncStatus by vm.syncStatus.collectAsStateWithLifecycle()
  val lastSyncMs by vm.lastSyncMs.collectAsStateWithLifecycle()
  val statusMessage by vm.statusMessage.collectAsStateWithLifecycle()

  val navController = rememberNavController()
  val backStackEntry by navController.currentBackStackEntryAsState()
  val currentRoute = backStackEntry?.destination?.route ?: AppRoutes.BUILD

  val snackbarHostState = remember { SnackbarHostState() }
  LaunchedEffect(statusMessage) {
    statusMessage?.let { msg ->
      snackbarHostState.showSnackbar(msg)
      vm.consumeStatusMessage()
    }
  }

  fun navigateTo(route: String) {
    navController.navigate(route) {
      popUpTo(navController.graph.findStartDestination().id) {
        saveState = true
      }
      launchSingleTop = true
      restoreState = true
    }
  }

  SkyArenaLabTheme(themeMode = themeMode) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
      val useNavRail = maxWidth >= 600.dp

      Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
          if (!useNavRail) {
            NavigationBar(
              containerColor = MaterialTheme.colorScheme.surface,
              tonalElevation = 4.dp
            ) {
              NAV_TABS.forEach { tab ->
                val selected = currentRoute == tab.route
                NavigationBarItem(
                  selected = selected,
                  onClick = { navigateTo(tab.route) },
                  icon = {
                    Icon(
                      imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                      contentDescription = tab.label
                    )
                  },
                  label = { Text(tab.label) },
                  modifier = Modifier.testTag(tab.testTag)
                )
              }
            }
          }
        }
      ) { innerPadding ->
        Row(
          modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
        ) {
          if (useNavRail) {
            NavigationRail(
              containerColor = MaterialTheme.colorScheme.surface
            ) {
              NAV_TABS.forEach { tab ->
                val selected = currentRoute == tab.route
                NavigationRailItem(
                  selected = selected,
                  onClick = { navigateTo(tab.route) },
                  icon = {
                    Icon(
                      imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                      contentDescription = tab.label
                    )
                  },
                  label = { Text(tab.label) },
                  modifier = Modifier.testTag(tab.testTag)
                )
              }
            }
          }

          Box(modifier = Modifier.weight(1f)) {
            NavHost(
              navController = navController,
              startDestination = AppRoutes.BUILD
            ) {
              composable(AppRoutes.BUILD) {
                BuildScreen(
                  state = builderState,
                  ownedMap = ownedMap,
                  totemSpdPercent = totemSpd,
                  totalCatalogCount = allMonsters.size,
                  syncStatus = syncStatus,
                  onSelectMode = vm::selectMode,
                  onSelectStrategy = vm::selectStrategy,
                  onToggleOwnedOnly = vm::toggleUseOwnedOnly,
                  onToggleLock = vm::toggleLockMonster,
                  onSetSlotMember = vm::setMemberInSlot,
                  onGetReplacements = vm::getReplacementsForSlot,
                  onToggleThreat = vm::toggleEnemyThreat,
                  onClearThreats = vm::clearEnemyThreats,
                  onClearLocks = vm::clearLocks,
                  onOptimize = vm::runOptimizer,
                  onCycleNext = vm::cycleNextSuggestion,
                  onLoadSuggestion = vm::loadSuggestion,
                  onSaveTeam = vm::saveCurrentTeam,
                  onToggleMonsterOwned = vm::toggleMonsterOwned,
                  onSaveMonsterCustomInfo = vm::saveMonsterCustomInfo,
                  onBuildAround = { monster ->
                    vm.lockAndBuildAround(monster)
                    navigateTo(AppRoutes.BUILD)
                  },
                  onGoToMonsters = { navigateTo(AppRoutes.MONSTERS) },
                  onUseMyBox = vm::buildFromMyBox
                )
              }

              composable(AppRoutes.MONSTERS) {
                MonsterBoxScreen(
                  monsters = filteredMonsters,
                  totalCatalogCount = allMonsters.size,
                  syncStatus = syncStatus,
                  filter = boxFilter,
                  ownedMap = ownedMap,
                  onQueryChange = vm::updateBoxQuery,
                  onToggleElement = vm::setBoxElement,
                  onToggleStar = vm::setBoxStars,
                  onToggleRole = vm::setBoxRole,
                  onToggleOwnedOnly = vm::toggleBoxOwnedOnly,
                  onToggleF2pOnly = vm::toggleBoxF2pOnly,
                  onResetFilters = vm::resetBoxFilters,
                  onToggleMonsterOwned = vm::toggleMonsterOwned,
                  onSaveMonsterCustomInfo = vm::saveMonsterCustomInfo,
                  onBuildAround = { monster ->
                    vm.lockAndBuildAround(monster)
                    navigateTo(AppRoutes.BUILD)
                  },
                  onFindTeamsFromBox = {
                    vm.buildFromMyBox()
                    navigateTo(AppRoutes.BUILD)
                  },
                  onLoadF2pCore = vm::loadF2pStarterBox,
                  onRefreshCatalog = { vm.syncLiveCatalog(silent = false) }
                )
              }

              composable(AppRoutes.SAVED) {
                SavedTeamsScreen(
                  teams = savedTeams,
                  onLoadTeam = { team ->
                    vm.loadSavedTeamIntoBuilder(team)
                    navigateTo(AppRoutes.BUILD)
                  },
                  onUpdateTeam = vm::updateSavedTeam,
                  onDeleteTeam = vm::deleteSavedTeam,
                  onGoToBuilder = { navigateTo(AppRoutes.BUILD) }
                )
              }

              composable(AppRoutes.TOOLS) {
                ToolsScreen(
                  ownedMap = ownedMap,
                  totemSpdPercent = totemSpd,
                  themeMode = themeMode,
                  totalCatalogCount = allMonsters.size,
                  syncStatus = syncStatus,
                  lastSyncMs = lastSyncMs,
                  onSyncCatalog = { vm.syncLiveCatalog(silent = false) },
                  onSetTotemSpd = vm::setSkyTotemPercent,
                  onSetThemeMode = vm::setThemeMode,
                  onLoadF2pStarter = vm::loadF2pStarterBox,
                  onClearBox = vm::clearOwnedBox,
                  onExportJson = vm::exportJson,
                  onImportJson = vm::importJson,
                  onMessage = vm::postMessage
                )
              }
            }
          }
        }
      }
    }
  }
}
