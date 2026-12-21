package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.OpenInNew
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.catalog.MonsterCatalog
import com.example.data.local.SavedTeamEntity
import com.example.data.model.PvpMode
import com.example.data.model.TeamStrategy
import com.example.ui.components.MonsterAvatar
import com.example.ui.components.SynergyScoreRing

@Composable
fun SavedTeamsScreen(
  teams: List<SavedTeamEntity>,
  onLoadTeam: (SavedTeamEntity) -> Unit,
  onUpdateTeam: (SavedTeamEntity, String, String) -> Unit,
  onDeleteTeam: (Int) -> Unit,
  onGoToBuilder: () -> Unit
) {
  var filterMode by remember { mutableStateOf<PvpMode?>(null) }
  var editingTeam by remember { mutableStateOf<SavedTeamEntity?>(null) }
  var deletingTeam by remember { mutableStateOf<SavedTeamEntity?>(null) }

  val filtered = remember(teams, filterMode) {
    if (filterMode == null) teams else teams.filter { it.modeName == filterMode?.name }
  }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .widthIn(max = 760.dp)
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp)
        .padding(top = 12.dp)
    ) {
      Text(
        text = "Saved Teams",
        style = MaterialTheme.typography.headlineSmall
      )
      Text(
        text = "Stored locally on your device • ${teams.size} total",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )
    }

    if (teams.isNotEmpty()) {
      LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        item {
          FilterChip(
            selected = filterMode == null,
            onClick = { filterMode = null },
            label = { Text("All (${teams.size})") },
            modifier = Modifier.heightIn(min = 48.dp)
          )
        }
        items(PvpMode.entries) { mode ->
          val count = teams.count { it.modeName == mode.name }
          if (count > 0) {
            FilterChip(
              selected = filterMode == mode,
              onClick = { filterMode = if (filterMode == mode) null else mode },
              label = { Text("${mode.shortName} ($count)") },
              modifier = Modifier.heightIn(min = 48.dp)
            )
          }
        }
      }
    }

    LazyColumn(
      modifier = Modifier.weight(1f),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      if (filtered.isEmpty()) {
        item {
          Surface(
            color = MaterialTheme.colorScheme.surfaceContainer,
            shape = RoundedCornerShape(22.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(
              modifier = Modifier.padding(20.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
              Image(
                painter = painterResource(id = R.drawable.img_empty_teams),
                contentDescription = "Empty rune pedestal awaiting saved teams",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                  .fillMaxWidth()
                  .height(170.dp)
                  .clip(RoundedCornerShape(16.dp))
              )
              Text(
                text = if (teams.isEmpty()) "No Saved Teams Yet" else "No Teams in ${filterMode?.shortName}",
                style = MaterialTheme.typography.titleLarge
              )
              Text(
                text = "Optimize a lineup in the Builder and tap Save to keep your favorite Arena, RTA, and Siege squads ready offline.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
              Button(
                onClick = onGoToBuilder,
                modifier = Modifier.heightIn(min = 48.dp)
              ) {
                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Open Team Builder")
              }
            }
          }
        }
      } else {
        items(filtered, key = { it.id }) { team ->
          val mode = PvpMode.entries.firstOrNull { it.name == team.modeName } ?: PvpMode.AO
          val strat = TeamStrategy.entries.firstOrNull { it.name == team.strategyName } ?: TeamStrategy.AUTO
          val members = remember(team.memberIdsCsv) {
            MonsterCatalog.getByIds(team.memberIdsCsv.split(","))
          }
          Surface(
            onClick = { onLoadTeam(team) },
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.surfaceContainer,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(
              modifier = Modifier.padding(14.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                SynergyScoreRing(score = team.synergyScore, size = 50.dp)
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = team.name,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                  )
                  Text(
                    text = "${mode.shortName} • ${strat.label}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary
                  )
                }
                IconButton(onClick = { editingTeam = team }) {
                  Icon(Icons.Outlined.Edit, contentDescription = "Edit team")
                }
                IconButton(onClick = { deletingTeam = team }) {
                  Icon(
                    Icons.Outlined.Delete,
                    contentDescription = "Delete team",
                    tint = MaterialTheme.colorScheme.error
                  )
                }
              }

              Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                members.forEach { m ->
                  Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.width(54.dp)
                  ) {
                    MonsterAvatar(
                      monster = m,
                      size = 44.dp,
                      isLeader = m.id == team.leaderId
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                      text = m.name.replace(" (2A)", ""),
                      style = MaterialTheme.typography.labelSmall,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis
                    )
                  }
                }
              }

              if (team.notes.isNotBlank()) {
                Text(
                  text = team.notes,
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
              }

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
              ) {
                TextButton(onClick = { onLoadTeam(team) }) {
                  Icon(Icons.Outlined.OpenInNew, null, modifier = Modifier.size(16.dp))
                  Spacer(Modifier.width(4.dp))
                  Text("Load in Builder")
                }
              }
            }
          }
        }
      }
    }
  }

  editingTeam?.let { team ->
    var name by remember { mutableStateOf(team.name) }
    var notes by remember { mutableStateOf(team.notes) }
    AlertDialog(
      onDismissRequest = { editingTeam = null },
      title = { Text("Edit Saved Team") },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Team Name") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
          )
          OutlinedTextField(
            value = notes,
            onValueChange = { notes = it },
            label = { Text("Notes") },
            maxLines = 3,
            modifier = Modifier.fillMaxWidth()
          )
        }
      },
      confirmButton = {
        Button(onClick = {
          onUpdateTeam(team, name, notes)
          editingTeam = null
        }) { Text("Save") }
      },
      dismissButton = {
        TextButton(onClick = { editingTeam = null }) { Text("Cancel") }
      }
    )
  }

  deletingTeam?.let { team ->
    AlertDialog(
      onDismissRequest = { deletingTeam = null },
      title = { Text("Delete Team?") },
      text = { Text("Remove \"${team.name}\" from your local saved teams?") },
      confirmButton = {
        Button(onClick = {
          onDeleteTeam(team.id)
          deletingTeam = null
        }) { Text("Delete") }
      },
      dismissButton = {
        TextButton(onClick = { deletingTeam = null }) { Text("Cancel") }
      }
    )
  }
}
