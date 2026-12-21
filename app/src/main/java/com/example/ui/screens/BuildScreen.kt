package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkAdd
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.LockOpen
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Speed
import androidx.compose.material.icons.outlined.SwapHoriz
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.Sync
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.catalog.MonsterCatalog
import com.example.data.model.Monster
import com.example.data.model.OwnedMonsterInfo
import com.example.data.model.PvpMode
import com.example.data.model.TeamStrategy
import com.example.data.model.TeamSuggestion
import com.example.data.remote.CatalogSyncStatus
import com.example.ui.components.EmptyBannerCard
import com.example.ui.components.MonsterAvatar
import com.example.ui.components.MonsterDetailSheet
import com.example.ui.components.MonsterPickerDialog
import com.example.ui.components.SynergyScoreRing
import com.example.ui.state.BuilderUiState
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.accentColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BuildScreen(
  state: BuilderUiState,
  ownedMap: Map<String, OwnedMonsterInfo>,
  totemSpdPercent: Int,
  totalCatalogCount: Int,
  syncStatus: CatalogSyncStatus,
  onSelectMode: (PvpMode) -> Unit,
  onSelectStrategy: (TeamStrategy) -> Unit,
  onToggleOwnedOnly: (Boolean) -> Unit,
  onToggleLock: (String) -> Unit,
  onSetSlotMember: (Int, Monster) -> Unit,
  onGetReplacements: (Int) -> List<Monster>,
  onToggleThreat: (String) -> Unit,
  onClearThreats: () -> Unit,
  onClearLocks: () -> Unit,
  onOptimize: () -> Unit,
  onCycleNext: () -> Unit,
  onLoadSuggestion: (TeamSuggestion, Int) -> Unit,
  onSaveTeam: (String, String) -> Unit,
  onToggleMonsterOwned: (String) -> Unit,
  onSaveMonsterCustomInfo: (String, String, String, String) -> Unit,
  onBuildAround: (Monster) -> Unit,
  onGoToMonsters: () -> Unit,
  onUseMyBox: () -> Unit
) {
  var showCounterPicker by remember { mutableStateOf(false) }
  var pickingSlotIndex by remember { mutableStateOf<Int?>(null) }
  var showThreatDialog by remember { mutableStateOf(false) }
  var showSaveDialog by remember { mutableStateOf(false) }
  var detailMonster by remember { mutableStateOf<Monster?>(null) }

  val eval = state.activeEvaluation

  Box(modifier = Modifier.fillMaxSize()) {
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .widthIn(max = 760.dp)
        .align(Alignment.TopCenter),
      contentPadding = PaddingValues(bottom = 28.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      // Hero Banner Header (opens directly into utility!)
      item {
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .height(148.dp)
        ) {
          Image(
            painter = painterResource(id = R.drawable.img_arena_hero_banner),
            contentDescription = "Floating sky arena citadel backdrop",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
          )
          Box(
            modifier = Modifier
              .fillMaxSize()
              .background(
                Brush.verticalGradient(
                  colors = listOf(
                    MaterialTheme.colorScheme.background.copy(alpha = 0.45f),
                    MaterialTheme.colorScheme.background.copy(alpha = 0.72f),
                    MaterialTheme.colorScheme.background
                  )
                )
              )
          )
          Column(
            modifier = Modifier
              .fillMaxSize()
              .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.Bottom
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
              val badgeColor = when (syncStatus) {
                is CatalogSyncStatus.Synced -> EmeraldSuccess
                is CatalogSyncStatus.Syncing -> MaterialTheme.colorScheme.secondary
                is CatalogSyncStatus.Error -> MaterialTheme.colorScheme.primary
                CatalogSyncStatus.Idle -> EmeraldSuccess
              }
              val badgeIcon = when (syncStatus) {
                is CatalogSyncStatus.Synced -> Icons.Rounded.CloudDone
                is CatalogSyncStatus.Syncing -> Icons.Rounded.Sync
                is CatalogSyncStatus.Error -> Icons.Rounded.WarningAmber
                CatalogSyncStatus.Idle -> Icons.Rounded.CloudDone
              }
              val badgeLabel = when (syncStatus) {
                is CatalogSyncStatus.Synced -> "LIVE SWARFARM • NO SIGN-IN"
                is CatalogSyncStatus.Syncing -> "SYNCING SWARFARM…"
                is CatalogSyncStatus.Error -> "CACHED ROSTER • NO SIGN-IN"
                CatalogSyncStatus.Idle -> "LIVE CATALOG • NO SIGN-IN"
              }
              Surface(
                color = badgeColor.copy(alpha = 0.18f),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, badgeColor.copy(alpha = 0.55f))
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                  Icon(
                    imageVector = badgeIcon,
                    contentDescription = null,
                    tint = badgeColor,
                    modifier = Modifier.size(12.dp)
                  )
                  Text(
                    text = badgeLabel,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                    color = badgeColor
                  )
                }
              }
            }
            Spacer(Modifier.height(6.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.Bottom
            ) {
              Column {
                Text(
                  text = "Sky Arena Lab",
                  style = MaterialTheme.typography.displaySmall,
                  color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                  text = "$totalCatalogCount Monsters • ${ownedMap.size} in My Box",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
              }

              // All vs My Box pill switch
              Surface(
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.92f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
              ) {
                Row(modifier = Modifier.padding(3.dp)) {
                  SourcePill(
                    label = "All",
                    selected = !state.useOwnedOnly,
                    testTag = "source_all_toggle",
                    onClick = { onToggleOwnedOnly(false) }
                  )
                  SourcePill(
                    label = if (ownedMap.isNotEmpty()) "Box (${ownedMap.size})" else "My Box",
                    selected = state.useOwnedOnly,
                    testTag = "source_box_toggle",
                    onClick = { onToggleOwnedOnly(true) }
                  )
                }
              }
            }
          }
        }
      }

      // Content Mode Chips
      item {
        LazyRow(
          contentPadding = PaddingValues(horizontal = 16.dp),
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          items(PvpMode.entries) { mode ->
            val selected = mode == state.mode
            FilterChip(
              selected = selected,
              onClick = { onSelectMode(mode) },
              label = { Text(mode.shortName, style = MaterialTheme.typography.labelLarge) },
              colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = MaterialTheme.colorScheme.primary,
                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
              ),
              modifier = Modifier
                .heightIn(min = 48.dp)
                .testTag("mode_chip_${mode.name.lowercase()}")
            )
          }
        }
      }

      // Strategy Chips
      item {
        LazyRow(
          contentPadding = PaddingValues(horizontal = 16.dp),
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          items(TeamStrategy.entries) { strategy ->
            val selected = strategy == state.strategy
            FilterChip(
              selected = selected,
              onClick = { onSelectStrategy(strategy) },
              label = { Text(strategy.label) },
              colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                selectedLabelColor = MaterialTheme.colorScheme.secondary
              ),
              modifier = Modifier.heightIn(min = 40.dp)
            )
          }
        }
      }

      // Live Box Status Banner
      item {
        val isBoxMode = state.useOwnedOnly
        val ownedCount = ownedMap.size
        val bannerBg = if (isBoxMode) EmeraldSuccess.copy(alpha = 0.13f)
        else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
        val bannerBorder = if (isBoxMode) EmeraldSuccess.copy(alpha = 0.45f)
        else MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
        val bannerFg = if (isBoxMode) EmeraldSuccess else MaterialTheme.colorScheme.primary

        Surface(
          color = bannerBg,
          shape = RoundedCornerShape(14.dp),
          border = BorderStroke(1.dp, bannerBorder),
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
        ) {
          Row(
            modifier = Modifier.padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Icon(
              imageVector = if (isBoxMode) Icons.Outlined.CheckCircle else Icons.Rounded.AutoAwesome,
              contentDescription = null,
              tint = bannerFg,
              modifier = Modifier.size(18.dp)
            )
            Text(
              text = when {
                isBoxMode && ownedCount >= state.mode.teamSize ->
                  "Built strictly from your $ownedCount selected monsters"
                isBoxMode ->
                  "Selected $ownedCount/${state.mode.teamSize} needed for ${state.mode.shortName}"
                ownedCount >= state.mode.teamSize ->
                  "$ownedCount monsters in your box — tap to build only from yours"
                else ->
                  "Select the monsters you own to auto-build your personal teams"
              },
              style = MaterialTheme.typography.bodySmall,
              modifier = Modifier.weight(1f)
            )
            if (!isBoxMode && ownedCount >= state.mode.teamSize) {
              TextButton(onClick = onUseMyBox) { Text("Use My Box") }
            } else {
              TextButton(onClick = onGoToMonsters) {
                Text(if (isBoxMode) "Edit Box" else "Select")
              }
            }
          }
        }
      }

      // Collapsible Enemy Counter Picker
      item {
        Surface(
          color = MaterialTheme.colorScheme.surfaceContainer,
          shape = RoundedCornerShape(16.dp),
          border = BorderStroke(
            1.dp,
            if (state.enemyThreatIds.isNotEmpty()) MaterialTheme.colorScheme.error.copy(alpha = 0.55f)
            else MaterialTheme.colorScheme.outlineVariant
          ),
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
        ) {
          Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 40.dp)
                .clickable { showCounterPicker = !showCounterPicker },
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
              ) {
                Icon(
                  imageVector = Icons.Outlined.Shield,
                  contentDescription = null,
                  tint = if (state.enemyThreatIds.isNotEmpty()) MaterialTheme.colorScheme.error
                  else MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.size(18.dp)
                )
                Text(
                  text = if (state.enemyThreatIds.isEmpty()) "Counter Enemy Team (Optional)"
                  else "Countering ${state.enemyThreatIds.size} threat${if (state.enemyThreatIds.size > 1) "s" else ""}",
                  style = MaterialTheme.typography.titleSmall
                )
              }
              Row(verticalAlignment = Alignment.CenterVertically) {
                if (state.enemyThreatIds.isNotEmpty()) {
                  TextButton(onClick = onClearThreats) { Text("Clear") }
                }
                Icon(
                  imageVector = if (showCounterPicker) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                  contentDescription = "Toggle counter picker"
                )
              }
            }

            if (state.enemyThreatIds.isNotEmpty()) {
              FlowRow(
                modifier = Modifier.padding(top = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
              ) {
                MonsterCatalog.getByIds(state.enemyThreatIds).forEach { threat ->
                  Surface(
                    onClick = { onToggleThreat(threat.id) },
                    color = MaterialTheme.colorScheme.errorContainer,
                    shape = RoundedCornerShape(10.dp)
                  ) {
                    Row(
                      modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                      Text(
                        text = threat.name,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer
                      )
                      Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Remove threat",
                        tint = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.size(14.dp)
                      )
                    }
                  }
                }
              }
            }

            AnimatedVisibility(visible = showCounterPicker) {
              Column(modifier = Modifier.padding(top = 10.dp)) {
                Text(
                  text = "Tap common meta threats or search all monsters:",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(8.dp))
                FlowRow(
                  horizontalArrangement = Arrangement.spacedBy(6.dp),
                  verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                  MonsterCatalog.getByIds(MonsterCatalog.commonThreatIds).take(12).forEach { threat ->
                    val picked = threat.id in state.enemyThreatIds
                    Surface(
                      onClick = { onToggleThreat(threat.id) },
                      shape = RoundedCornerShape(10.dp),
                      color = if (picked) MaterialTheme.colorScheme.errorContainer
                      else MaterialTheme.colorScheme.surfaceContainerHigh,
                      border = BorderStroke(
                        1.dp,
                        if (picked) MaterialTheme.colorScheme.error else Color.Transparent
                      )
                    ) {
                      Text(
                        text = threat.name,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (picked) MaterialTheme.colorScheme.onErrorContainer
                        else MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp)
                      )
                    }
                  }
                }
                TextButton(
                  onClick = { showThreatDialog = true },
                  modifier = Modifier.padding(top = 4.dp)
                ) {
                  Text("+ Pick from all $totalCatalogCount monsters")
                }
              }
            }
          }
        }
      }

      // Empty Box Warning OR Active Team Stage
      if (state.emptyPoolMessage != null) {
        item {
          Box(modifier = Modifier.padding(horizontal = 16.dp)) {
            EmptyBannerCard(
              icon = Icons.Outlined.WarningAmber,
              title = "Not Enough Monsters in Box",
              message = state.emptyPoolMessage,
              actionLabel = "Add Monsters in Box",
              onAction = onGoToMonsters
            )
          }
        }
      } else if (eval != null) {
        // Active Team Formation Card
        item {
          Surface(
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(22.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 16.dp)
          ) {
            Column(
              modifier = Modifier.padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
              // Header with Score Ring & Title
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                SynergyScoreRing(score = eval.score, size = 66.dp)
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = eval.title,
                    style = MaterialTheme.typography.titleLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                  )
                  Text(
                    text = "${eval.mode.fullName} • ${eval.archetype.label}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary
                  )
                  Spacer(Modifier.height(4.dp))
                  Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                  ) {
                    eval.leader?.leaderSkill?.takeIf { it.appliesTo(eval.mode) }?.let { lead ->
                      Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(6.dp)
                      ) {
                        Text(
                          text = lead.formatted(),
                          style = MaterialTheme.typography.labelSmall,
                          color = MaterialTheme.colorScheme.primary,
                          modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                      }
                    }
                    Text(
                      text = "${eval.ownedCount}/${eval.members.size} Owned",
                      style = MaterialTheme.typography.labelSmall,
                      color = if (eval.ownedCount == eval.members.size) EmeraldSuccess
                      else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                  }
                }
              }

              // Formation Slots (3 or 4 cards side by side)
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
              ) {
                state.currentMembers.forEachIndexed { idx, monster ->
                  val isLocked = monster.id in state.lockedMonsterIds
                  val isLeader = eval.leader?.id == monster.id
                  val isOwned = ownedMap.containsKey(monster.id)
                  TeamSlotCard(
                    monster = monster,
                    isLeader = isLeader,
                    isLocked = isLocked,
                    isOwned = isOwned,
                    onTapCard = { detailMonster = monster },
                    onTapLock = { onToggleLock(monster.id) },
                    onTapSwap = { pickingSlotIndex = idx },
                    modifier = Modifier.weight(1f)
                  )
                }
              }

              // Primary Builder Action Bar
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
              ) {
                Button(
                  onClick = onOptimize,
                  modifier = Modifier
                    .weight(1.2f)
                    .heightIn(min = 48.dp)
                    .testTag("optimize_button"),
                  colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                  )
                ) {
                  Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                  Spacer(Modifier.width(6.dp))
                  Text("Optimize")
                }

                OutlinedButton(
                  onClick = onCycleNext,
                  modifier = Modifier
                    .weight(0.9f)
                    .heightIn(min = 48.dp)
                    .testTag("next_option_button")
                ) {
                  Icon(Icons.Rounded.Casino, contentDescription = null, modifier = Modifier.size(18.dp))
                  Spacer(Modifier.width(4.dp))
                  Text("Next")
                }

                Surface(
                  onClick = { showSaveDialog = true },
                  shape = RoundedCornerShape(24.dp),
                  color = MaterialTheme.colorScheme.secondaryContainer,
                  modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("save_team_button")
                ) {
                  Box(
                    modifier = Modifier.padding(horizontal = 14.dp),
                    contentAlignment = Alignment.Center
                  ) {
                    Icon(
                      imageVector = Icons.Outlined.BookmarkAdd,
                      contentDescription = "Save team",
                      tint = MaterialTheme.colorScheme.secondary,
                      modifier = Modifier.size(20.dp)
                    )
                  }
                }
              }

              if (state.lockedMonsterIds.isNotEmpty()) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Text(
                    text = "${state.lockedMonsterIds.size} monster${if (state.lockedMonsterIds.size > 1) "s" else ""} locked as anchor",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                  )
                  TextButton(onClick = onClearLocks) {
                    Text("Unlock All")
                  }
                }
              }
            }
          }
        }

        // Coverage Badges & Tactical Analysis
        item {
          Surface(
            color = MaterialTheme.colorScheme.surfaceContainer,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 16.dp)
          ) {
            Column(
              modifier = Modifier.padding(14.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
              Text(
                text = "KIT COVERAGE",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
              FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
              ) {
                eval.coverage.forEach { item ->
                  val bg = if (item.covered) EmeraldSuccess.copy(alpha = 0.14f)
                  else MaterialTheme.colorScheme.surfaceContainerHigh
                  val fg = if (item.covered) EmeraldSuccess
                  else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                  Surface(
                    color = bg,
                    shape = RoundedCornerShape(8.dp),
                    border = if (item.covered) BorderStroke(1.dp, EmeraldSuccess.copy(alpha = 0.35f)) else null
                  ) {
                    Row(
                      modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                      if (item.covered) {
                        Icon(
                          Icons.Rounded.Check,
                          contentDescription = null,
                          tint = fg,
                          modifier = Modifier.size(12.dp)
                        )
                      }
                      Text(
                        text = item.label,
                        style = MaterialTheme.typography.labelMedium,
                        color = fg
                      )
                    }
                  }
                }
              }

              if (eval.counterNotes.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                  Text(
                    text = "COUNTER MATCHUPS",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                  )
                  eval.counterNotes.forEach { note ->
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                      Icon(Icons.Outlined.Shield, null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(14.dp))
                      Text(note, style = MaterialTheme.typography.bodySmall)
                    }
                  }
                }
              }

              if (eval.strengths.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                  eval.strengths.forEach { s ->
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                      Icon(Icons.Outlined.CheckCircle, null, tint = EmeraldSuccess, modifier = Modifier.size(14.dp))
                      Text(s, style = MaterialTheme.typography.bodySmall)
                    }
                  }
                }
              }

              if (eval.warnings.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                  eval.warnings.forEach { w ->
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                      Icon(Icons.Outlined.WarningAmber, null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(14.dp))
                      Text(w, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                    }
                  }
                }
              }
            }
          }
        }

        // Turn Order & Speed Tune Timeline
        item {
          Surface(
            color = MaterialTheme.colorScheme.surfaceContainer,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 16.dp)
          ) {
            Column(
              modifier = Modifier.padding(14.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                  Icon(Icons.Outlined.Speed, null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(16.dp))
                  Text(
                    text = "RECOMMENDED TURN ORDER",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                  )
                }
                Text(
                  text = "Totem +$totemSpdPercent%",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.secondary
                )
              }

              eval.turnOrder.forEach { entry ->
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                  Box(
                    modifier = Modifier
                      .size(24.dp)
                      .clip(CircleShape)
                      .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                    contentAlignment = Alignment.Center
                  ) {
                    Text(
                      text = entry.order.toString(),
                      style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                      color = MaterialTheme.colorScheme.primary
                    )
                  }
                  MonsterAvatar(monster = entry.monster, size = 34.dp, showElementBadge = false)
                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = entry.monster.name,
                      style = MaterialTheme.typography.titleSmall,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis
                    )
                    Text(
                      text = entry.roleTag + (entry.speedWarning?.let { " • $it" } ?: ""),
                      style = MaterialTheme.typography.bodySmall,
                      color = if (entry.speedWarning != null) MaterialTheme.colorScheme.error
                      else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                  }
                  Column(horizontalAlignment = Alignment.End) {
                    Text(
                      text = "${entry.recommendedMinSpd}+",
                      style = MaterialTheme.typography.titleSmall.copy(fontFamily = JetBrainsMonoFontFamily),
                      color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                      text = if (entry.userCustomSpd != null) "Yours: ${entry.userCustomSpd}"
                      else "Base ${entry.monster.baseSpd}",
                      style = MaterialTheme.typography.labelSmall,
                      color = if (entry.speedWarning != null) MaterialTheme.colorScheme.error
                      else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                  }
                }
              }
            }
          }
        }
      }

      // Top Ranked Suggestions List
      if (state.suggestions.size > 1) {
        item {
          Text(
            text = "TOP OPTIMIZED OPTIONS (${state.suggestions.size})",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp)
          )
        }
        itemsIndexed(state.suggestions, key = { _, s -> s.id }) { idx, sug ->
          val active = idx == state.activeSuggestionIndex
          Surface(
            onClick = { onLoadSuggestion(sug, idx) },
            shape = RoundedCornerShape(16.dp),
            color = if (active) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.25f)
            else MaterialTheme.colorScheme.surfaceContainer,
            border = BorderStroke(
              1.dp,
              if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
            ),
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 16.dp)
          ) {
            Row(
              modifier = Modifier.padding(12.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
              SynergyScoreRing(score = sug.score, size = 46.dp)
              Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                  text = sug.title,
                  style = MaterialTheme.typography.titleSmall,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
                Text(
                  text = "${sug.archetype.label} • ${sug.ownedCount}/${sug.members.size} Owned",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                  sug.members.forEach { m ->
                    MonsterAvatar(
                      monster = m,
                      size = 30.dp,
                      showElementBadge = true,
                      isLeader = sug.leader?.id == m.id
                    )
                  }
                }
              }
            }
          }
        }
      }
    }
  }

  // Dialogs & Bottom Sheets
  pickingSlotIndex?.let { slotIdx ->
    val current = state.currentMembers.getOrNull(slotIdx)
    val recommended = remember(slotIdx, state.currentMembers, state.mode, state.strategy, state.useOwnedOnly) {
      onGetReplacements(slotIdx)
    }
    val eligible = remember(state.mode, state.useOwnedOnly, ownedMap, totalCatalogCount) {
      MonsterCatalog.all.filter { m ->
        m.stars <= state.mode.maxStars &&
          (!state.useOwnedOnly || ownedMap.containsKey(m.id)) &&
          state.currentMembers.none { it.id == m.id && it.id != current?.id }
      }
    }
    MonsterPickerDialog(
      title = "Swap Slot ${slotIdx + 1}",
      subtitle = current?.let { "Replacing ${it.name} — top synergy matches first" } ?: "Pick a monster",
      recommended = recommended,
      allEligible = eligible,
      ownedIds = ownedMap.keys,
      onPick = { picked ->
        onSetSlotMember(slotIdx, picked)
        pickingSlotIndex = null
      },
      onDismiss = { pickingSlotIndex = null }
    )
  }

  if (showThreatDialog) {
    MonsterPickerDialog(
      title = "Add Enemy Threat",
      subtitle = "Optimizer boosts counters, Oblivion, Strip & Anti-Revive",
      recommended = MonsterCatalog.getByIds(MonsterCatalog.commonThreatIds),
      allEligible = MonsterCatalog.all,
      ownedIds = ownedMap.keys,
      selectedIds = state.enemyThreatIds.toSet(),
      onPick = { threat ->
        onToggleThreat(threat.id)
        showThreatDialog = false
      },
      onDismiss = { showThreatDialog = false }
    )
  }

  if (showSaveDialog && eval != null) {
    var teamName by remember { mutableStateOf(eval.title) }
    var teamNotes by remember { mutableStateOf("") }
    AlertDialog(
      onDismissRequest = { showSaveDialog = false },
      title = { Text("Save Team Locally") },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = teamName,
            onValueChange = { teamName = it },
            label = { Text("Team Name") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
          )
          OutlinedTextField(
            value = teamNotes,
            onValueChange = { teamNotes = it },
            label = { Text("Notes / Counter Target") },
            placeholder = { Text("e.g. Safe into Vanessa/Triton/Camilla") },
            maxLines = 2,
            modifier = Modifier.fillMaxWidth()
          )
        }
      },
      confirmButton = {
        Button(
          onClick = {
            onSaveTeam(teamName, teamNotes)
            showSaveDialog = false
          }
        ) { Text("Save") }
      },
      dismissButton = {
        TextButton(onClick = { showSaveDialog = false }) { Text("Cancel") }
      }
    )
  }

  detailMonster?.let { m ->
    MonsterDetailSheet(
      monster = m,
      ownedInfo = ownedMap[m.id],
      onDismiss = { detailMonster = null },
      onToggleOwned = { onToggleMonsterOwned(m.id) },
      onSaveCustomInfo = { spd, runes, notes -> onSaveMonsterCustomInfo(m.id, spd, runes, notes) },
      onBuildAround = { onBuildAround(m) }
    )
  }
}

@Composable
private fun SourcePill(
  label: String,
  selected: Boolean,
  testTag: String,
  onClick: () -> Unit
) {
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(20.dp),
    color = if (selected) MaterialTheme.colorScheme.primary else Color.Transparent,
    modifier = Modifier
      .heightIn(min = 38.dp)
      .testTag(testTag)
  ) {
    Box(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
      contentAlignment = Alignment.Center
    ) {
      Text(
        text = label,
        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
        color = if (selected) MaterialTheme.colorScheme.onPrimary
        else MaterialTheme.colorScheme.onSurfaceVariant
      )
    }
  }
}

@Composable
private fun TeamSlotCard(
  monster: Monster,
  isLeader: Boolean,
  isLocked: Boolean,
  isOwned: Boolean,
  onTapCard: () -> Unit,
  onTapLock: () -> Unit,
  onTapSwap: () -> Unit,
  modifier: Modifier = Modifier
) {
  Surface(
    onClick = onTapCard,
    shape = RoundedCornerShape(14.dp),
    color = MaterialTheme.colorScheme.surfaceContainer,
    border = BorderStroke(
      width = if (isLocked) 1.5.dp else 1.dp,
      color = if (isLocked) MaterialTheme.colorScheme.primary
      else monster.element.accentColor().copy(alpha = 0.35f)
    ),
    modifier = modifier
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 4.dp, vertical = 8.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
      MonsterAvatar(monster = monster, size = 44.dp, isLeader = isLeader)
      Text(
        text = monster.name.replace(" (2A)", ""),
        style = MaterialTheme.typography.labelMedium,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
      )
      Text(
        text = monster.primaryRole.label,
        style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
      )
      if (isOwned) {
        Text(
          text = "OWNED",
          style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp),
          color = EmeraldSuccess
        )
      } else {
        Text(
          text = "SPD ${monster.baseSpd}",
          style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp),
          color = MaterialTheme.colorScheme.secondary
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
      ) {
        Box(
          modifier = Modifier
            .minimumInteractiveComponentSize()
            .size(32.dp)
            .clip(CircleShape)
            .clickable(onClick = onTapLock),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = if (isLocked) Icons.Outlined.Lock else Icons.Outlined.LockOpen,
            contentDescription = if (isLocked) "Unlock ${monster.name}" else "Lock ${monster.name}",
            tint = if (isLocked) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(16.dp)
          )
        }
        Box(
          modifier = Modifier
            .minimumInteractiveComponentSize()
            .size(32.dp)
            .clip(CircleShape)
            .clickable(onClick = onTapSwap),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = Icons.Outlined.SwapHoriz,
            contentDescription = "Swap ${monster.name}",
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(16.dp)
          )
        }
      }
    }
  }
}
