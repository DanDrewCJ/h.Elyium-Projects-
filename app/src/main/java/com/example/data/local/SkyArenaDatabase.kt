package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
  entities = [
    OwnedMonsterEntity::class,
    SavedTeamEntity::class,
    UserPrefsEntity::class,
    CachedMonsterEntity::class
  ],
  version = 2,
  exportSchema = false
)
abstract class SkyArenaDatabase : RoomDatabase() {
  abstract fun skyArenaDao(): SkyArenaDao

  companion object {
    @Volatile
    private var INSTANCE: SkyArenaDatabase? = null

    private val MIGRATION_1_2 = object : Migration(1, 2) {
      override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
          """
          CREATE TABLE IF NOT EXISTS `cached_monsters` (
            `id` TEXT NOT NULL,
            `swarfarmId` INTEGER NOT NULL,
            `name` TEXT NOT NULL,
            `family` TEXT NOT NULL,
            `elementName` TEXT NOT NULL,
            `stars` INTEGER NOT NULL,
            `isSecondAwakened` INTEGER NOT NULL,
            `isF2p` INTEGER NOT NULL,
            `baseSpd` INTEGER NOT NULL,
            `baseHp` INTEGER NOT NULL,
            `baseAtk` INTEGER NOT NULL,
            `baseDef` INTEGER NOT NULL,
            `primaryRoleName` TEXT NOT NULL,
            `secondaryRoleName` TEXT,
            `tagsCsv` TEXT NOT NULL,
            `leaderStatName` TEXT,
            `leaderPercent` INTEGER,
            `leaderScopeName` TEXT,
            `recommendedRunes` TEXT NOT NULL,
            `mainStats` TEXT NOT NULL,
            `turnPriority` INTEGER NOT NULL,
            `boostPercent` INTEGER NOT NULL,
            `strongModesCsv` TEXT NOT NULL,
            `synergyIdsCsv` TEXT NOT NULL,
            `counterIdsCsv` TEXT NOT NULL,
            `summary` TEXT NOT NULL,
            `pvpTier` INTEGER NOT NULL,
            `imageUrl` TEXT,
            `updatedAt` INTEGER NOT NULL,
            PRIMARY KEY(`id`)
          )
          """.trimIndent()
        )
      }
    }

    fun getInstance(context: Context): SkyArenaDatabase =
      INSTANCE ?: synchronized(this) {
        INSTANCE ?: Room.databaseBuilder(
          context.applicationContext,
          SkyArenaDatabase::class.java,
          "sky_arena_lab.db"
        )
          .addMigrations(MIGRATION_1_2)
          .fallbackToDestructiveMigration(true)
          .build()
          .also { INSTANCE = it }
      }
  }
}
