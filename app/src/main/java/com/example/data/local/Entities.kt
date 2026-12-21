package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "owned_monsters")
data class OwnedMonsterEntity(
  @PrimaryKey val monsterId: String,
  val customSpeed: Int? = null,
  val customRuneSet: String = "",
  val notes: String = "",
  val addedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "saved_teams")
data class SavedTeamEntity(
  @PrimaryKey(autoGenerate = true) val id: Int = 0,
  val name: String,
  val modeName: String,
  val strategyName: String,
  val leaderId: String?,
  val memberIdsCsv: String,
  val synergyScore: Int,
  val notes: String = "",
  val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "user_prefs")
data class UserPrefsEntity(
  @PrimaryKey val key: String,
  val value: String
)

/**
 * Local Room cache of the live Swarfarm REST API monster catalog so all 1,000+
 * real Summoners War monsters & official portrait URLs load instantaneously after sync.
 */
@Entity(tableName = "cached_monsters")
data class CachedMonsterEntity(
  @PrimaryKey val id: String,
  val swarfarmId: Int,
  val name: String,
  val family: String,
  val elementName: String,
  val stars: Int,
  val isSecondAwakened: Boolean,
  val isF2p: Boolean,
  val baseSpd: Int,
  val baseHp: Int,
  val baseAtk: Int,
  val baseDef: Int,
  val primaryRoleName: String,
  val secondaryRoleName: String?,
  val tagsCsv: String,
  val leaderStatName: String?,
  val leaderPercent: Int?,
  val leaderScopeName: String?,
  val recommendedRunes: String,
  val mainStats: String,
  val turnPriority: Int,
  val boostPercent: Int,
  val strongModesCsv: String,
  val synergyIdsCsv: String,
  val counterIdsCsv: String,
  val summary: String,
  val pvpTier: Int,
  val imageUrl: String?,
  val updatedAt: Long = System.currentTimeMillis()
)
