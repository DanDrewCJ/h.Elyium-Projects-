package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.BookmarkAdded
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.catalog.MonsterCatalog
import com.example.data.model.Element
import com.example.data.model.Monster
import com.example.data.model.MonsterRole
import com.example.data.model.OwnedMonsterInfo
import com.example.data.remote.CatalogSyncStatus
import com.example.ui.components.EmptyBannerCard
import com.example.ui.components.MonsterAvatar
import com.example.ui.components.MonsterDetailSheet
import com.example.ui.components.TierPill
import com.example.ui.state.BoxFilterState
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.accentColor
import com.example.ui.theme.containerColor

@Composable
fun MonsterBoxScreen(
  monsters: List<Monster>,
  totalCatalogCount: Int,
  syncStatus: CatalogSyncStatus,
  filter: BoxFilterState,
  ownedMap: Map<String, OwnedMonsterInfo>,
  onQueryChange: (String) -> Unit,
  onToggleElement: (Element) -> Unit,
  onToggleStar: (Int) -> Unit,
  onToggleRole: (MonsterRole) -> Unit,
  onToggleOwnedOnly: () -> Unit,
  onToggleF2pOnly: () -> Unit,
  onResetFilters: () -> Unit,
  onToggleMonsterOwned: (String) -> Unit,
  onSaveMonsterCustomInfo: (String, String, String, String) -> Unit,
  onBuildAround: (Monster) -> Unit,
  onFindTeamsFromBox: () -> Unit,
  onLoadF2pCore: () -> Unit,
  onRefreshCatalog: () -> Unit
) {
  var detailMonster by remember { mutableStateOf<Monster?>(null) }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .widthIn(max = 760.dp)
  ) {
    // Sticky Header + Search
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp)
        .padding(top = 12.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = "Full Catalog ($totalCatalogCount)",
            style = MaterialTheme.typography.headlineSmall
          )
          Text(
            text = "Tap the check icon on monsters you own (${ownedMap.size} selected)",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
          val hasActiveFilter = filter.element != null || filter.starFilter != null ||
            filter.role != null || filter.ownedOnly || filter.f2pOnly || filter.query.isNotBlank()
          if (hasActiveFilter) {
            TextButton(onClick = onResetFilters) {
              Text("Reset")
            }
          }
          IconButton(
            onClick = onRefreshCatalog,
            enabled = syncStatus !is CatalogSyncStatus.Syncing,
            modifier = Modifier
              .size(48.dp)
              .testTag("refresh_catalog_button")
          ) {
            Icon(
              imageVector = Icons.Rounded.Refresh,
              contentDescription = "Sync live catalog from Swarfarm",
              tint = if (syncStatus is CatalogSyncStatus.Syncing) {
                MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
              } else {
                MaterialTheme.colorScheme.secondary
              }
            )
          }
        }
      }

      OutlinedTextField(
        value = filter.query,
        onValueChange = onQueryChange,
        placeholder = { Text("Search name, role, or skill (e.g. oblivion, strip)") },
        leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
        trailingIcon = {
          if (filter.query.isNotBlank()) {
            IconButton(onClick = { onQueryChange("") }) {
              Icon(Icons.Outlined.Close, contentDescription = "Clear search")
            }
          }
        },
        singleLine = true,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("monster_search_input")
      )

      when (syncStatus) {
        is CatalogSyncStatus.Syncing -> {
          Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            if (syncStatus.total > 0) {
              LinearProgressIndicator(
                progress = { (syncStatus.fetched.toFloat() / syncStatus.total.toFloat()).coerceIn(0f, 1f) },
                modifier = Modifier.fillMaxWidth()
              )
            } else {
              LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }
            Text(
              text = "Syncing live monsters from Swarfarm… ${syncStatus.fetched}" +
                if (syncStatus.total > 0) " / ${syncStatus.total}" else "",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.secondary
            )
          }
        }
        is CatalogSyncStatus.Error -> {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Text(
              text = "Using cached roster (${syncStatus.message})",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.error,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
              modifier = Modifier.weight(1f)
            )
            TextButton(onClick = onRefreshCatalog) {
              Text("Retry")
            }
          }
        }
        else -> Unit
      }
    }

    Spacer(Modifier.height(8.dp))

    // Element & Quick Filters
    LazyRow(
      contentPadding = PaddingValues(horizontal = 16.dp),
      horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
      item {
        FilterChip(
          selected = filter.ownedOnly,
          onClick = onToggleOwnedOnly,
          label = { Text("My Box (${ownedMap.size})") },
          colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = EmeraldSuccess.copy(alpha = 0.2f),
            selectedLabelColor = EmeraldSuccess
          ),
          modifier = Modifier.heightIn(min = 48.dp)
        )
      }
      item {
        FilterChip(
          selected = filter.f2pOnly,
          onClick = onToggleF2pOnly,
          label = { Text("F2P") },
          modifier = Modifier.heightIn(min = 48.dp)
        )
      }
      if (ownedMap.isEmpty()) {
        item {
          FilterChip(
            selected = false,
            onClick = onLoadF2pCore,
            label = { Text("+ F2P Core (${MonsterCatalog.f2pStarterBoxIds.size})") },
            colors = FilterChipDefaults.filterChipColors(
              containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
              labelColor = MaterialTheme.colorScheme.primary
            ),
            modifier = Modifier.heightIn(min = 48.dp)
          )
        }
      }
      items(Element.entries) { elem ->
        val selected = filter.element == elem
        FilterChip(
          selected = selected,
          onClick = { onToggleElement(elem) },
          label = { Text(elem.displayName) },
          colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = elem.containerColor(),
            selectedLabelColor = elem.accentColor()
          ),
          modifier = Modifier.heightIn(min = 48.dp)
        )
      }
      items(listOf(5 to "5★", 4 to "4★", 3 to "2-3★/2A")) { (stars, label) ->
        FilterChip(
          selected = filter.starFilter == stars,
          onClick = { onToggleStar(stars) },
          label = { Text(label) },
          modifier = Modifier.heightIn(min = 48.dp)
        )
      }
    }

    // Role Filters
    LazyRow(
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
      horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
      items(MonsterRole.entries) { role ->
        FilterChip(
          selected = filter.role == role,
          onClick = { onToggleRole(role) },
          label = { Text(role.label, style = MaterialTheme.typography.labelMedium) },
          modifier = Modifier.heightIn(min = 40.dp)
        )
      }
    }

    // Monster List
    LazyColumn(
      modifier = Modifier.weight(1f),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      if (monsters.isEmpty()) {
        item {
          EmptyBannerCard(
            icon = Icons.Outlined.Search,
            title = "No Monsters Match",
            message = "Try clearing your filters or searching by element, role, or skill tag.",
            actionLabel = "Reset Filters",
            onAction = onResetFilters
          )
        }
      } else {
        items(monsters, key = { it.id }) { monster ->
          val ownedInfo = ownedMap[monster.id]
          val isOwned = ownedInfo != null
          Surface(
            onClick = { detailMonster = monster },
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainer,
            border = if (isOwned) BorderStroke(1.dp, EmeraldSuccess.copy(alpha = 0.45f)) else null,
            modifier = Modifier
              .fillMaxWidth()
              .testTag("monster_row_${monster.id}")
          ) {
            Row(
              modifier = Modifier.padding(start = 12.dp, top = 10.dp, bottom = 10.dp, end = 4.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
              MonsterAvatar(monster = monster, size = 48.dp)
              Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                  Text(
                    text = monster.name,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                  )
                  TierPill(monster.pvpTier)
                  if (monster.isF2p) {
                    Surface(
                      color = MaterialTheme.colorScheme.secondaryContainer,
                      shape = RoundedCornerShape(5.dp)
                    ) {
                      Text(
                        text = "F2P",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                      )
                    }
                  }
                }
                Text(
                  text = "${monster.element.displayName} ${monster.family} • ${monster.displayStars}",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
                Row(
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Text(
                    text = monster.allRoles.joinToString(" / ") { it.label },
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                  )
                  Text(
                    text = if (ownedInfo?.customSpeed != null) "SPD ${ownedInfo.customSpeed}★"
                    else "Base ${monster.baseSpd}",
                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily),
                    color = MaterialTheme.colorScheme.secondary
                  )
                }
              }

              IconButton(
                onClick = { onBuildAround(monster) },
                modifier = Modifier.size(48.dp)
              ) {
                Icon(
                  imageVector = Icons.Rounded.AutoAwesome,
                  contentDescription = "Build team around ${monster.name}",
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(20.dp)
                )
              }

              IconButton(
                onClick = { onToggleMonsterOwned(monster.id) },
                modifier = Modifier
                  .size(48.dp)
                  .testTag("toggle_owned_${monster.id}")
              ) {
                Icon(
                  imageVector = if (isOwned) Icons.Outlined.BookmarkAdded else Icons.Outlined.RadioButtonUnchecked,
                  contentDescription = if (isOwned) "Remove ${monster.name} from box" else "Add ${monster.name} to box",
                  tint = if (isOwned) EmeraldSuccess else MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.size(22.dp)
                )
              }
            }
          }
        }
      }
    }
    // Sticky Find Teams action bar at the bottom of the Box screen
    Surface(
      color = MaterialTheme.colorScheme.surface,
      tonalElevation = 6.dp,
      shadowElevation = 6.dp,
      border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
      modifier = Modifier.fillMaxWidth()
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = "${ownedMap.size} Monster${if (ownedMap.size == 1) "" else "s"} Selected",
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
            color = if (ownedMap.size >= 3) EmeraldSuccess else MaterialTheme.colorScheme.onSurface
          )
          Text(
            text = when {
              ownedMap.size >= 4 -> "Ready for Arena, RTA & Siege!"
              ownedMap.size == 3 -> "Ready for 3v3 Siege (pick 1+ for AO/RTA)"
              else -> "Pick ${3 - ownedMap.size} more to auto-build teams"
            },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
        }
        Button(
          onClick = onFindTeamsFromBox,
          enabled = ownedMap.size >= 3,
          colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
          ),
          modifier = Modifier
            .heightIn(min = 48.dp)
            .testTag("find_teams_from_box_button")
        ) {
          Text("Find Teams")
          Spacer(Modifier.width(6.dp))
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
            contentDescription = null,
            modifier = Modifier.size(18.dp)
          )
        }
      }
    }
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
