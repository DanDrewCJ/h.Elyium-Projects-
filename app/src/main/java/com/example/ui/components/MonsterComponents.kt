package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BookmarkAdded
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.data.catalog.MonsterCatalog
import com.example.data.model.Element
import com.example.data.model.Monster
import com.example.data.model.OwnedMonsterInfo
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.accentColor
import com.example.ui.theme.containerColor
import com.example.ui.theme.contentOnAccent

fun Element.iconVector(): ImageVector = when (this) {
  Element.FIRE -> Icons.Rounded.LocalFireDepartment
  Element.WATER -> Icons.Rounded.WaterDrop
  Element.WIND -> Icons.Rounded.Bolt
  Element.LIGHT -> Icons.Rounded.WbSunny
  Element.DARK -> Icons.Rounded.DarkMode
}

@Composable
fun MonsterAvatar(
  monster: Monster,
  size: Dp = 48.dp,
  showElementBadge: Boolean = true,
  isLeader: Boolean = false
) {
  val elemColor = monster.element.accentColor()
  val bgContainer = monster.element.containerColor()
  val context = LocalContext.current
  val initials = remember(monster.name) {
    val parts = monster.name.replace("(2A)", "").trim().split(" ", "&").filter { it.isNotBlank() }
    when {
      parts.size >= 2 -> "${parts[0].first()}${parts[1].first()}".uppercase()
      else -> monster.name.take(2).uppercase()
    }
  }
  val imageRequest = remember(monster.imageUrl, context) {
    monster.imageUrl?.takeIf { it.isNotBlank() }?.let { url ->
      ImageRequest.Builder(context)
        .data(url)
        .crossfade(true)
        .build()
    }
  }

  Box(modifier = Modifier.size(size)) {
    Box(
      modifier = Modifier
        .fillMaxSize()
        .clip(RoundedCornerShape(size * 0.28f))
        .background(
          Brush.linearGradient(
            listOf(bgContainer, MaterialTheme.colorScheme.surfaceContainerHigh)
          )
        )
        .border(
          width = if (isLeader) 2.dp else 1.5.dp,
          color = if (isLeader) MaterialTheme.colorScheme.primary else elemColor.copy(alpha = 0.7f),
          shape = RoundedCornerShape(size * 0.28f)
        ),
      contentAlignment = Alignment.Center
    ) {
      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
          text = initials,
          style = MaterialTheme.typography.titleMedium.copy(
            fontSize = (size.value * 0.31f).sp,
            fontWeight = FontWeight.Bold
          ),
          color = elemColor
        )
        if (monster.isSecondAwakened && size >= 44.dp) {
          Text(
            text = "2A",
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp),
            color = MaterialTheme.colorScheme.primary
          )
        }
      }
      if (imageRequest != null) {
        AsyncImage(
          model = imageRequest,
          contentDescription = monster.name,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize()
        )
      }
    }

    if (showElementBadge) {
      Box(
        modifier = Modifier
          .align(Alignment.BottomEnd)
          .size(size * 0.36f)
          .clip(CircleShape)
          .background(elemColor)
          .border(1.5.dp, MaterialTheme.colorScheme.surface, CircleShape),
        contentAlignment = Alignment.Center
      ) {
        Icon(
          imageVector = monster.element.iconVector(),
          contentDescription = monster.element.displayName,
          tint = monster.element.contentOnAccent(),
          modifier = Modifier.size(size * 0.22f)
        )
      }
    }

    if (isLeader) {
      Box(
        modifier = Modifier
          .align(Alignment.TopStart)
          .clip(RoundedCornerShape(6.dp))
          .background(MaterialTheme.colorScheme.primary)
          .padding(horizontal = 4.dp, vertical = 1.dp)
      ) {
        Text(
          text = "L",
          style = MaterialTheme.typography.labelSmall.copy(
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold
          ),
          color = MaterialTheme.colorScheme.onPrimary
        )
      }
    }
  }
}

@Composable
fun SynergyScoreRing(
  score: Int,
  modifier: Modifier = Modifier,
  size: Dp = 64.dp
) {
  val animatedSweep by animateFloatAsState(
    targetValue = (score.coerceIn(0, 100) / 100f) * 360f,
    animationSpec = tween(durationMillis = 420),
    label = "synergySweep"
  )
  val trackColor = MaterialTheme.colorScheme.outlineVariant
  val progressColor = when {
    score >= 88 -> EmeraldSuccess
    score >= 76 -> MaterialTheme.colorScheme.primary
    score >= 64 -> MaterialTheme.colorScheme.secondary
    else -> MaterialTheme.colorScheme.error
  }

  Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
    Canvas(modifier = Modifier.fillMaxSize().padding(4.dp)) {
      drawArc(
        color = trackColor,
        startAngle = 0f,
        sweepAngle = 360f,
        useCenter = false,
        style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round)
      )
      drawArc(
        color = progressColor,
        startAngle = -90f,
        sweepAngle = animatedSweep,
        useCenter = false,
        style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round)
      )
    }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
      Text(
        text = score.toString(),
        style = MaterialTheme.typography.titleLarge.copy(
          fontFamily = JetBrainsMonoFontFamily,
          fontWeight = FontWeight.Bold,
          fontSize = (size.value * 0.30f).sp
        ),
        color = progressColor
      )
      Text(
        text = "SYN",
        style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp),
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )
    }
  }
}

@Composable
fun TierPill(tier: Int) {
  val label = when (tier) {
    5 -> "S+"
    4 -> "A"
    3 -> "B"
    else -> "C"
  }
  val bg = when (tier) {
    5 -> MaterialTheme.colorScheme.primaryContainer
    4 -> MaterialTheme.colorScheme.secondaryContainer
    else -> MaterialTheme.colorScheme.surfaceContainerHigh
  }
  val fg = when (tier) {
    5 -> MaterialTheme.colorScheme.primary
    4 -> MaterialTheme.colorScheme.secondary
    else -> MaterialTheme.colorScheme.onSurfaceVariant
  }
  Surface(color = bg, shape = RoundedCornerShape(6.dp)) {
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
      color = fg,
      modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
    )
  }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun MonsterDetailSheet(
  monster: Monster,
  ownedInfo: OwnedMonsterInfo?,
  onDismiss: () -> Unit,
  onToggleOwned: () -> Unit,
  onSaveCustomInfo: (speedText: String, runeSet: String, notes: String) -> Unit,
  onBuildAround: () -> Unit
) {
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
  val isOwned = ownedInfo != null
  var speedText by remember(ownedInfo) { mutableStateOf(ownedInfo?.customSpeed?.toString() ?: "") }
  var runeText by remember(ownedInfo) { mutableStateOf(ownedInfo?.customRuneSet ?: "") }
  var notesText by remember(ownedInfo) { mutableStateOf(ownedInfo?.notes ?: "") }
  var editingBuild by remember { mutableStateOf(false) }

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = MaterialTheme.colorScheme.surface
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 20.dp)
        .padding(bottom = 28.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      // Header
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
      ) {
        MonsterAvatar(monster = monster, size = 60.dp)
        Column(modifier = Modifier.weight(1f)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Text(
              text = monster.name,
              style = MaterialTheme.typography.headlineSmall,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
            TierPill(tier = monster.pvpTier)
          }
          Text(
            text = "${monster.element.displayName} ${monster.family} • ${monster.displayStars}" +
              if (monster.isF2p) " • F2P" else "",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
          Row(
            modifier = Modifier.padding(top = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
          ) {
            repeat(monster.stars) {
              Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(14.dp)
              )
            }
          }
        }
      }

      // Action row
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        Button(
          onClick = {
            onBuildAround()
            onDismiss()
          },
          modifier = Modifier
            .weight(1f)
            .heightIn(min = 48.dp)
            .testTag("build_around_button"),
          colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
          )
        ) {
          Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
          Spacer(Modifier.width(6.dp))
          Text("Build Around")
        }

        Surface(
          onClick = onToggleOwned,
          shape = RoundedCornerShape(24.dp),
          color = if (isOwned) EmeraldSuccess.copy(alpha = 0.16f) else MaterialTheme.colorScheme.surfaceContainerHigh,
          border = BorderStroke(
            1.dp,
            if (isOwned) EmeraldSuccess else MaterialTheme.colorScheme.outline
          ),
          modifier = Modifier
            .heightIn(min = 48.dp)
            .testTag("detail_toggle_owned")
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            Icon(
              imageVector = if (isOwned) Icons.Outlined.BookmarkAdded else Icons.Outlined.RadioButtonUnchecked,
              contentDescription = null,
              tint = if (isOwned) EmeraldSuccess else MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(18.dp)
            )
            Text(
              text = if (isOwned) "In Box" else "Add to Box",
              style = MaterialTheme.typography.labelLarge,
              color = if (isOwned) EmeraldSuccess else MaterialTheme.colorScheme.onSurface
            )
          }
        }
      }

      // Summary
      Surface(
        color = MaterialTheme.colorScheme.surfaceContainer,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Text(
          text = monster.summary,
          style = MaterialTheme.typography.bodyLarge,
          modifier = Modifier.padding(14.dp)
        )
      }

      // Base stats grid
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        StatBox("SPD", monster.baseSpd.toString(), MaterialTheme.colorScheme.secondary, Modifier.weight(1f))
        StatBox("HP", monster.baseHp.toString(), EmeraldSuccess, Modifier.weight(1f))
        StatBox("ATK", monster.baseAtk.toString(), MaterialTheme.colorScheme.primary, Modifier.weight(1f))
        StatBox("DEF", monster.baseDef.toString(), MaterialTheme.colorScheme.tertiary, Modifier.weight(1f))
      }

      // Leader Skill & Runes
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        Surface(
          color = MaterialTheme.colorScheme.surfaceContainer,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.weight(1f)
        ) {
          Column(modifier = Modifier.padding(12.dp)) {
            Text(
              text = "RECOMMENDED RUNES",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(4.dp))
            Text(
              text = monster.recommendedRunes,
              style = MaterialTheme.typography.titleSmall,
              color = MaterialTheme.colorScheme.secondary
            )
            Text(
              text = monster.mainStats,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }
        }

        Surface(
          color = MaterialTheme.colorScheme.surfaceContainer,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.weight(1f)
        ) {
          Column(modifier = Modifier.padding(12.dp)) {
            Text(
              text = "LEADER SKILL",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(4.dp))
            Text(
              text = monster.leaderSkill?.formatted() ?: "None",
              style = MaterialTheme.typography.titleSmall,
              color = if (monster.leaderSkill != null) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
              text = monster.allRoles.joinToString(" • ") { it.label },
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
          }
        }
      }

      // Utility tags
      Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
          text = "UTILITY & MECHANICS",
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        FlowRow(
          horizontalArrangement = Arrangement.spacedBy(6.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          monster.tags.forEach { tag ->
            Surface(
              color = MaterialTheme.colorScheme.surfaceContainerHigh,
              shape = RoundedCornerShape(8.dp)
            ) {
              Text(
                text = tag.label,
                style = MaterialTheme.typography.labelMedium,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
              )
            }
          }
        }
      }

      // Best Synergies & Counters
      val synergies = remember(monster.id) { MonsterCatalog.getByIds(monster.synergyIds).take(6) }
      if (synergies.isNotEmpty()) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Text(
            text = "TOP TEAMMATES",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            synergies.forEach { mate ->
              Surface(
                color = mate.element.containerColor(),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, mate.element.accentColor().copy(alpha = 0.45f))
              ) {
                Text(
                  text = mate.name,
                  style = MaterialTheme.typography.labelMedium,
                  color = mate.element.accentColor(),
                  modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                )
              }
            }
          }
        }
      }

      val counters = remember(monster.id) { MonsterCatalog.getByIds(monster.counterIds).take(6) }
      if (counters.isNotEmpty()) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Text(
            text = "STRONG AGAINST",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            counters.forEach { target ->
              Surface(
                color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.65f),
                shape = RoundedCornerShape(8.dp)
              ) {
                Text(
                  text = target.name,
                  style = MaterialTheme.typography.labelMedium,
                  color = MaterialTheme.colorScheme.onErrorContainer,
                  modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                )
              }
            }
          }
        }
      }

      // Local My Rune / Speed editor when owned
      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column {
          Text(
            text = "My Rune Build (Local)",
            style = MaterialTheme.typography.titleSmall
          )
          Text(
            text = if (ownedInfo?.customSpeed != null) {
              "Saved SPD: ${ownedInfo.customSpeed} • Used by Speed Tuner"
            } else {
              "Optional — enter your total SPD for exact tuning"
            },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
        TextButton(onClick = { editingBuild = !editingBuild }) {
          Text(if (editingBuild) "Hide" else "Edit")
        }
      }

      if (editingBuild) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
              value = speedText,
              onValueChange = { speedText = it.filter(Char::isDigit).take(3) },
              label = { Text("Total SPD") },
              placeholder = { Text("e.g. 295") },
              singleLine = true,
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
              modifier = Modifier.weight(0.42f)
            )
            OutlinedTextField(
              value = runeText,
              onValueChange = { runeText = it },
              label = { Text("Rune Sets") },
              placeholder = { Text("Swift / Will") },
              singleLine = true,
              modifier = Modifier.weight(0.58f)
            )
          }
          OutlinedTextField(
            value = notesText,
            onValueChange = { notesText = it },
            label = { Text("Artifact / Build Notes") },
            placeholder = { Text("e.g. +14% DMG on Fire, slot 4 HP%") },
            maxLines = 2,
            modifier = Modifier.fillMaxWidth()
          )
          Button(
            onClick = {
              onSaveCustomInfo(speedText, runeText, notesText)
              editingBuild = false
            },
            modifier = Modifier
              .fillMaxWidth()
              .heightIn(min = 48.dp)
          ) {
            Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
            Text("Save Rune Notes Locally")
          }
        }
      }
    }
  }
}

@Composable
private fun StatBox(
  label: String,
  value: String,
  accent: androidx.compose.ui.graphics.Color,
  modifier: Modifier = Modifier
) {
  Surface(
    color = MaterialTheme.colorScheme.surfaceContainer,
    shape = RoundedCornerShape(10.dp),
    modifier = modifier
  ) {
    Column(
      modifier = Modifier.padding(vertical = 8.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )
      Text(
        text = value,
        style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFontFamily),
        color = accent
      )
    }
  }
}

@Composable
fun MonsterPickerDialog(
  title: String,
  subtitle: String,
  recommended: List<Monster>,
  allEligible: List<Monster>,
  ownedIds: Set<String>,
  selectedIds: Set<String> = emptySet(),
  onPick: (Monster) -> Unit,
  onDismiss: () -> Unit
) {
  var search by remember { mutableStateOf("") }
  val filtered = remember(search, allEligible, recommended) {
    val q = search.trim().lowercase()
    if (q.isEmpty()) {
      (recommended + allEligible).distinctBy { it.id }
    } else {
      allEligible.filter {
        it.name.lowercase().contains(q) ||
          it.family.lowercase().contains(q) ||
          it.element.displayName.lowercase().contains(q) ||
          it.primaryRole.label.lowercase().contains(q)
      }
    }
  }

  Dialog(onDismissRequest = onDismiss) {
    Surface(
      shape = RoundedCornerShape(24.dp),
      color = MaterialTheme.colorScheme.surface,
      border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
      modifier = Modifier
        .fillMaxWidth()
        .heightIn(max = 580.dp)
    ) {
      Column(modifier = Modifier.padding(16.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text(text = title, style = MaterialTheme.typography.titleLarge)
            Text(
              text = subtitle,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }
          IconButton(onClick = onDismiss) {
            Icon(Icons.Outlined.Close, contentDescription = "Close picker")
          }
        }

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
          value = search,
          onValueChange = { search = it },
          placeholder = { Text("Search name, element, role…") },
          leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(10.dp))

        LazyColumn(
          modifier = Modifier.weight(1f, fill = false),
          verticalArrangement = Arrangement.spacedBy(8.dp),
          contentPadding = PaddingValues(bottom = 8.dp)
        ) {
          items(filtered, key = { it.id }) { monster ->
            val isSelected = monster.id in selectedIds
            val isOwned = monster.id in ownedIds
            val isTopPick = recommended.any { it.id == monster.id } && search.isBlank()

            Surface(
              onClick = { onPick(monster) },
              shape = RoundedCornerShape(14.dp),
              color = if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
              else MaterialTheme.colorScheme.surfaceContainer,
              border = if (isSelected) BorderStroke(1.dp, MaterialTheme.colorScheme.primary) else null,
              modifier = Modifier.fillMaxWidth()
            ) {
              Row(
                modifier = Modifier.padding(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
              ) {
                MonsterAvatar(monster = monster, size = 44.dp)
                Column(modifier = Modifier.weight(1f)) {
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
                    if (isTopPick) {
                      Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = "High synergy",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(14.dp)
                      )
                    }
                  }
                  Text(
                    text = "${monster.element.displayName} • ${monster.primaryRole.label} • SPD ${monster.baseSpd}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                  )
                }
                if (isOwned) {
                  Icon(
                    imageVector = Icons.Outlined.CheckCircle,
                    contentDescription = "Owned",
                    tint = EmeraldSuccess,
                    modifier = Modifier.size(18.dp)
                  )
                }
                TierPill(monster.pvpTier)
              }
            }
          }
        }
      }
    }
  }
}

@Composable
fun EmptyBannerCard(
  icon: ImageVector,
  title: String,
  message: String,
  actionLabel: String? = null,
  onAction: (() -> Unit)? = null
) {
  Surface(
    color = MaterialTheme.colorScheme.surfaceContainer,
    shape = RoundedCornerShape(18.dp),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    modifier = Modifier.fillMaxWidth()
  ) {
    Column(
      modifier = Modifier.padding(20.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(34.dp)
      )
      Text(text = title, style = MaterialTheme.typography.titleMedium)
      Text(
        text = message,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )
      if (actionLabel != null && onAction != null) {
        Spacer(Modifier.height(4.dp))
        Button(onClick = onAction, modifier = Modifier.heightIn(min = 48.dp)) {
          Text(actionLabel)
        }
      }
    }
  }
}
