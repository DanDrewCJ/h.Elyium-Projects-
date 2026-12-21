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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Backup
import androidx.compose.material.icons.outlined.CloudSync
import androidx.compose.material.icons.outlined.DeleteSweep
import androidx.compose.material.icons.outlined.GroupAdd
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.Restore
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Speed
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.catalog.MonsterCatalog
import com.example.data.model.AppThemeMode
import com.example.data.model.Element
import com.example.data.model.OwnedMonsterInfo
import com.example.data.remote.CatalogSyncStatus
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.accentColor
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt
import kotlinx.coroutines.launch

@Composable
fun ToolsScreen(
  ownedMap: Map<String, OwnedMonsterInfo>,
  totemSpdPercent: Int,
  themeMode: AppThemeMode,
  totalCatalogCount: Int,
  syncStatus: CatalogSyncStatus,
  lastSyncMs: Long?,
  onSyncCatalog: () -> Unit,
  onSetTotemSpd: (Int) -> Unit,
  onSetThemeMode: (AppThemeMode) -> Unit,
  onLoadF2pStarter: () -> Unit,
  onClearBox: () -> Unit,
  onExportJson: suspend () -> String,
  onImportJson: (String) -> Unit,
  onMessage: (String) -> Unit
) {
  val scope = rememberCoroutineScope()
  val clipboard = LocalClipboardManager.current

  // Speed calculator state
  var openerSpdStr by remember { mutableStateOf("300") }
  var openerBaseStr by remember { mutableStateOf("111") }
  var followerBaseStr by remember { mutableStateOf("103") }
  var spdLeadPct by remember { mutableFloatStateOf(24f) }
  var atbBoostPct by remember { mutableFloatStateOf(30f) }

  var showImportDialog by remember { mutableStateOf(false) }
  var showClearConfirm by remember { mutableStateOf(false) }

  val calcResult = remember(openerSpdStr, openerBaseStr, followerBaseStr, spdLeadPct, atbBoostPct, totemSpdPercent) {
    val openerSpd = openerSpdStr.toIntOrNull()?.coerceIn(100, 420) ?: 300
    val openerBase = openerBaseStr.toIntOrNull()?.coerceIn(80, 140) ?: 111
    val followerBase = followerBaseStr.toIntOrNull()?.coerceIn(80, 140) ?: 103
    val bonus = (totemSpdPercent + spdLeadPct.roundToInt()) / 100.0
    val effOpener = openerSpd + openerBase * bonus
    val neededEff = effOpener * (1.0 - atbBoostPct / 100.0)
    val neededShown = (neededEff - followerBase * bonus).roundToInt().coerceAtLeast(followerBase)
    val ticksToMove = (effOpener / 100.0).roundToInt()
    Triple(effOpener.roundToInt(), neededShown, ticksToMove)
  }

  LazyColumn(
    modifier = Modifier
      .fillMaxSize()
      .widthIn(max = 760.dp),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    item {
      Column {
        Text("PvP Lab Tools", style = MaterialTheme.typography.headlineSmall)
        Text(
          text = "Live catalog sync, speed-tune tools & local JSON backup",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
      }
    }

    // Live Swarfarm Monster Catalog Sync Card
    item {
      val lastSyncLabel = remember(lastSyncMs) {
        if (lastSyncMs == null || lastSyncMs <= 0L) {
          "Pre-seeded catalog active — tap to fetch full live roster"
        } else {
          val fmt = SimpleDateFormat("MMM d, h:mm a", Locale.getDefault())
          "Last synced ${fmt.format(Date(lastSyncMs))}"
        }
      }
      val isSyncing = syncStatus is CatalogSyncStatus.Syncing
      Surface(
        color = MaterialTheme.colorScheme.surfaceContainer,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Icon(
              imageVector = if (syncStatus is CatalogSyncStatus.Synced) Icons.Rounded.CloudDone else Icons.Outlined.CloudSync,
              contentDescription = null,
              tint = if (syncStatus is CatalogSyncStatus.Synced) EmeraldSuccess else MaterialTheme.colorScheme.secondary
            )
            Column(modifier = Modifier.weight(1f)) {
              Text("Live Monster Catalog (Swarfarm)", style = MaterialTheme.typography.titleLarge)
              Text(
                text = "$totalCatalogCount monsters loaded • No sign-in required",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
            }
          }

          Text(
            text = when (syncStatus) {
              is CatalogSyncStatus.Syncing ->
                "Fetching public Swarfarm API… ${syncStatus.fetched}" +
                  if (syncStatus.total > 0) " / ${syncStatus.total}" else ""
              is CatalogSyncStatus.Error -> "Last sync failed: ${syncStatus.message}"
              is CatalogSyncStatus.Synced -> lastSyncLabel
              CatalogSyncStatus.Idle -> lastSyncLabel
            },
            style = MaterialTheme.typography.bodySmall,
            color = if (syncStatus is CatalogSyncStatus.Error) {
              MaterialTheme.colorScheme.error
            } else {
              MaterialTheme.colorScheme.onSurfaceVariant
            }
          )

          if (syncStatus is CatalogSyncStatus.Syncing) {
            if (syncStatus.total > 0) {
              LinearProgressIndicator(
                progress = { (syncStatus.fetched.toFloat() / syncStatus.total.toFloat()).coerceIn(0f, 1f) },
                modifier = Modifier.fillMaxWidth()
              )
            } else {
              LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }
          }

          Button(
            onClick = onSyncCatalog,
            enabled = !isSyncing,
            modifier = Modifier
              .fillMaxWidth()
              .heightIn(min = 48.dp)
              .testTag("sync_catalog_button")
          ) {
            Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
            Text(if (isSyncing) "Syncing Swarfarm…" else "Sync Full Catalog")
          }
        }
      }
    }

    // Sky Tribe Totem + Interactive Speed Tune Calculator
    item {
      Surface(
        color = MaterialTheme.colorScheme.surfaceContainer,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Icon(Icons.Outlined.Speed, null, tint = MaterialTheme.colorScheme.secondary)
            Text("Speed-Tune Calculator", style = MaterialTheme.typography.titleLarge)
          }

          Column {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text("Sky Tribe Totem (Global)", style = MaterialTheme.typography.titleSmall)
              Text(
                text = "+$totemSpdPercent%",
                style = MaterialTheme.typography.titleSmall.copy(fontFamily = JetBrainsMonoFontFamily),
                color = MaterialTheme.colorScheme.secondary
              )
            }
            Slider(
              value = totemSpdPercent.toFloat(),
              onValueChange = { onSetTotemSpd(it.roundToInt()) },
              valueRange = 0f..15f,
              steps = 14
            )
          }

          Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
              value = openerSpdStr,
              onValueChange = { openerSpdStr = it.filter(Char::isDigit).take(3) },
              label = { Text("Opener SPD") },
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
              singleLine = true,
              modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
              value = openerBaseStr,
              onValueChange = { openerBaseStr = it.filter(Char::isDigit).take(3) },
              label = { Text("Opener Base") },
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
              singleLine = true,
              modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
              value = followerBaseStr,
              onValueChange = { followerBaseStr = it.filter(Char::isDigit).take(3) },
              label = { Text("Follow Base") },
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
              singleLine = true,
              modifier = Modifier.weight(1f)
            )
          }

          Column {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
              Text("SPD Leader Skill", style = MaterialTheme.typography.bodyMedium)
              Text(
                "${spdLeadPct.roundToInt()}%",
                style = MaterialTheme.typography.bodyMedium.copy(fontFamily = JetBrainsMonoFontFamily)
              )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
              listOf(0, 19, 24, 28, 30, 33).forEach { pct ->
                FilterChip(
                  selected = spdLeadPct.roundToInt() == pct,
                  onClick = { spdLeadPct = pct.toFloat() },
                  label = { Text("$pct%") },
                  modifier = Modifier.heightIn(min = 40.dp)
                )
              }
            }
          }

          Column {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
              Text("ATB Boost Amount", style = MaterialTheme.typography.bodyMedium)
              Text(
                "${atbBoostPct.roundToInt()}%",
                style = MaterialTheme.typography.bodyMedium.copy(fontFamily = JetBrainsMonoFontFamily)
              )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
              listOf(0, 15, 20, 25, 30).forEach { pct ->
                FilterChip(
                  selected = atbBoostPct.roundToInt() == pct,
                  onClick = { atbBoostPct = pct.toFloat() },
                  label = { Text("$pct%") },
                  modifier = Modifier.heightIn(min = 40.dp)
                )
              }
            }
          }

          Surface(
            color = MaterialTheme.colorScheme.secondaryContainer,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Column {
                Text(
                  text = "MIN FOLLOWER SPD",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.secondary
                )
                Text(
                  text = "Effective Opener: ${calcResult.first} SPD",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSecondaryContainer
                )
              }
              Text(
                text = "${calcResult.second}",
                style = MaterialTheme.typography.displaySmall.copy(
                  fontFamily = JetBrainsMonoFontFamily,
                  fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.secondary
              )
            }
          }
        }
      }
    }

    // Box Summary & F2P Starter Preset
    item {
      Surface(
        color = MaterialTheme.colorScheme.surfaceContainer,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Icon(Icons.Outlined.GroupAdd, null, tint = EmeraldSuccess)
            Text("My Monster Box (${ownedMap.size}/$totalCatalogCount)", style = MaterialTheme.typography.titleLarge)
          }

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Element.entries.forEach { elem ->
              val count = ownedMap.keys.count { MonsterCatalog.getById(it)?.element == elem }
              Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                  text = count.toString(),
                  style = MaterialTheme.typography.titleLarge.copy(fontFamily = JetBrainsMonoFontFamily),
                  color = elem.accentColor()
                )
                Text(
                  text = elem.shortLabel,
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
              }
            }
          }

          Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
              onClick = onLoadF2pStarter,
              modifier = Modifier
                .weight(1f)
                .heightIn(min = 48.dp)
            ) {
              Text("Load F2P Core (${MonsterCatalog.f2pStarterBoxIds.size})")
            }
            OutlinedButton(
              onClick = { showClearConfirm = true },
              enabled = ownedMap.isNotEmpty(),
              modifier = Modifier.heightIn(min = 48.dp)
            ) {
              Icon(Icons.Outlined.DeleteSweep, null, modifier = Modifier.size(18.dp))
              Spacer(Modifier.width(4.dp))
              Text("Clear")
            }
          }
        }
      }
    }

    // Offline JSON Backup / Restore
    item {
      Surface(
        color = MaterialTheme.colorScheme.surfaceContainer,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          Text("Local JSON Backup (No Cloud Needed)", style = MaterialTheme.typography.titleLarge)
          Text(
            text = "Copy or paste your Monster Box and Saved Teams as plain JSON directly via your clipboard.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
          Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
              onClick = {
                scope.launch {
                  val json = onExportJson()
                  clipboard.setText(AnnotatedString(json))
                  onMessage("Copied JSON backup to clipboard")
                }
              },
              modifier = Modifier
                .weight(1f)
                .heightIn(min = 48.dp)
            ) {
              Icon(Icons.Outlined.Backup, null, modifier = Modifier.size(18.dp))
              Spacer(Modifier.width(6.dp))
              Text("Copy Backup")
            }
            OutlinedButton(
              onClick = { showImportDialog = true },
              modifier = Modifier
                .weight(1f)
                .heightIn(min = 48.dp)
            ) {
              Icon(Icons.Outlined.Restore, null, modifier = Modifier.size(18.dp))
              Spacer(Modifier.width(6.dp))
              Text("Import JSON")
            }
          }
        }
      }
    }

    // Quick Counter Cheat Sheet
    item {
      Surface(
        color = MaterialTheme.colorScheme.surfaceContainer,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Icon(Icons.Outlined.Shield, null, tint = MaterialTheme.colorScheme.primary)
            Text("PvP Counter Quick Guide", style = MaterialTheme.typography.titleLarge)
          }
          CounterGuideRow("Passive Bruisers (Camilla, Kinki, Byungchul)", "Oblivion (Tesarion), Destroy, Pure/True DMG (Mo Long, Bolverk, Dominic)")
          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
          CounterGuideRow("Revive Defenses (Nana, Vanessa, Psamathe)", "Anti-Revive (Mephisto, Raki) or Cooldown Reset (Zaiross, Cheongpung, Sekhmet)")
          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
          CounterGuideRow("Buff / Immunity Stall (Woosa, Riley, Aaliyah)", "Irresistible Strip (Tiana), Buff Stealers (Chilling, Martina, Elsharion), Bolverk")
          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
          CounterGuideRow("Speed Cleave / Strip (Triton, Clara, Savannah)", "Haegang, Tian Lang, Leo, Abellio, or Shield/Will Turn-2")
        }
      }
    }

    // Appearance
    item {
      Surface(
        color = MaterialTheme.colorScheme.surfaceContainer,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Icon(Icons.Outlined.Palette, null, tint = MaterialTheme.colorScheme.tertiary)
            Text("Appearance", style = MaterialTheme.typography.titleLarge)
          }
          Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            AppThemeMode.entries.forEach { mode ->
              FilterChip(
                selected = themeMode == mode,
                onClick = { onSetThemeMode(mode) },
                label = { Text(mode.label) },
                modifier = Modifier.heightIn(min = 48.dp)
              )
            }
          }
        }
      }
    }
  }

  if (showImportDialog) {
    var jsonInput by remember { mutableStateOf("") }
    AlertDialog(
      onDismissRequest = { showImportDialog = false },
      title = { Text("Import JSON Backup") },
      text = {
        OutlinedTextField(
          value = jsonInput,
          onValueChange = { jsonInput = it },
          label = { Text("Paste JSON backup") },
          minLines = 4,
          maxLines = 8,
          modifier = Modifier.fillMaxWidth()
        )
      },
      confirmButton = {
        Button(onClick = {
          onImportJson(jsonInput)
          showImportDialog = false
        }) { Text("Import") }
      },
      dismissButton = {
        TextButton(onClick = { showImportDialog = false }) { Text("Cancel") }
      }
    )
  }

  if (showClearConfirm) {
    AlertDialog(
      onDismissRequest = { showClearConfirm = false },
      title = { Text("Clear Monster Box?") },
      text = { Text("This removes all owned monsters and custom rune notes from local storage.") },
      confirmButton = {
        Button(onClick = {
          onClearBox()
          showClearConfirm = false
        }) { Text("Clear Box") }
      },
      dismissButton = {
        TextButton(onClick = { showClearConfirm = false }) { Text("Cancel") }
      }
    )
  }
}

@Composable
private fun CounterGuideRow(threat: String, answer: String) {
  Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
    Text(text = threat, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
    Text(text = answer, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
  }
}
