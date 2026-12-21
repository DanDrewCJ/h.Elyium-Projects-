package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface SkyArenaDao {

  @Query("SELECT * FROM owned_monsters ORDER BY addedAt DESC")
  fun observeOwnedMonsters(): Flow<List<OwnedMonsterEntity>>

  @Query("SELECT * FROM owned_monsters")
  suspend fun getOwnedMonstersOnce(): List<OwnedMonsterEntity>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertOwnedMonster(entity: OwnedMonsterEntity)

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertOwnedMonsters(entities: List<OwnedMonsterEntity>)

  @Query("DELETE FROM owned_monsters WHERE monsterId = :monsterId")
  suspend fun removeOwnedMonster(monsterId: String)

  @Query("DELETE FROM owned_monsters")
  suspend fun clearOwnedMonsters()

  @Query("SELECT * FROM saved_teams ORDER BY createdAt DESC")
  fun observeSavedTeams(): Flow<List<SavedTeamEntity>>

  @Query("SELECT * FROM saved_teams")
  suspend fun getSavedTeamsOnce(): List<SavedTeamEntity>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertSavedTeam(team: SavedTeamEntity): Long

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertSavedTeams(teams: List<SavedTeamEntity>)

  @Query("DELETE FROM saved_teams WHERE id = :id")
  suspend fun deleteSavedTeam(id: Int)

  @Query("DELETE FROM saved_teams")
  suspend fun clearSavedTeams()

  @Query("SELECT * FROM user_prefs")
  fun observePrefs(): Flow<List<UserPrefsEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun setPref(pref: UserPrefsEntity)

  @Query("SELECT * FROM cached_monsters ORDER BY pvpTier DESC, stars DESC, name ASC")
  fun observeCachedMonsters(): Flow<List<CachedMonsterEntity>>

  @Query("SELECT COUNT(*) FROM cached_monsters")
  suspend fun getCachedMonsterCount(): Int

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertCachedMonsters(entities: List<CachedMonsterEntity>)

  @Query("DELETE FROM cached_monsters")
  suspend fun clearCachedMonsters()

  @Transaction
  suspend fun replaceCachedMonsters(entities: List<CachedMonsterEntity>) {
    clearCachedMonsters()
    upsertCachedMonsters(entities)
  }
}
