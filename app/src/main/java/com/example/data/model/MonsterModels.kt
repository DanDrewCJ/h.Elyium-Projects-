package com.example.data.model

import androidx.compose.runtime.Immutable

enum class Element(val displayName: String, val shortLabel: String) {
  FIRE("Fire", "FIR"),
  WATER("Water", "WAT"),
  WIND("Wind", "WND"),
  LIGHT("Light", "LGT"),
  DARK("Dark", "DRK");

  fun beats(other: Element): Boolean = when (this) {
    FIRE -> other == WIND
    WIND -> other == WATER
    WATER -> other == FIRE
    LIGHT -> other == DARK
    DARK -> other == LIGHT
  }

  fun isWeakTo(other: Element): Boolean = when (this) {
    FIRE -> other == WATER
    WATER -> other == WIND
    WIND -> other == FIRE
    LIGHT, DARK -> false
  }
}

enum class MonsterRole(val label: String) {
  STRIPPER("Stripper"),
  BOOSTER("Booster"),
  CLEAVE_DD("Cleave"),
  SNIPER("Sniper"),
  BRUISER("Bruiser"),
  CONTROL("Control"),
  DEF_BREAK("Def Break"),
  SUPPORT("Support"),
  HEALER("Healer"),
  REVIVER("Reviver"),
  ANTI_CLEAVE("Anti-Cleave"),
  BOMBER("Bomber")
}

enum class SkillTag(val label: String) {
  STRIP("Strip"),
  ATB_BOOST("ATB Boost"),
  ATB_REDUCE("ATB Pushback"),
  DEF_BREAK("DEF Break"),
  ATK_BUFF("ATK Buff"),
  DEF_BUFF("DEF Buff"),
  CRIT_BUFF("CR Buff"),
  SPD_BUFF("SPD Buff"),
  IMMUNITY("Immunity"),
  CLEANSE("Cleanse"),
  OBLIVION("Oblivion"),
  ANTI_REVIVE("Anti-Revive"),
  REVIVE("Revive"),
  HEAL("Heal"),
  SHIELD("Shield"),
  STUN("CC / Stun"),
  FREEZE("Freeze"),
  SLEEP("Sleep"),
  PROVOKE("Provoke"),
  SILENCE("Silence"),
  RESET("CD Reset"),
  BOMB("Bomb"),
  DOT("DOT"),
  DESTROY("Destroy"),
  IGNORE_DEF("Ignore DEF"),
  BRAND("Brand"),
  SLOW("SPD Slow"),
  GLANCING("Glancing"),
  INVINCIBLE("Invincible"),
  THREAT("Threat"),
  PASSIVE_CUT("Cut / Passive"),
  ANTI_CLEAVE("Anti-Cleave"),
  SPD_SCALE("SPD Scale"),
  HP_SCALE("HP Scale"),
  DEF_SCALE("DEF Scale"),
  SUSTAIN("Sustain"),
  BUFF_BLOCK("Block Buffs"),
  HEAL_BLOCK("Heal Block"),
  REFLECT("Counter"),
  DMG_REDUCE("Dmg Reduce")
}

enum class LeaderScope(val label: String) {
  ALL("All"),
  ARENA("Arena"),
  GUILD("Guild")
}

enum class LeaderStat(val label: String) {
  SPD("SPD"),
  HP("HP"),
  ATK("ATK"),
  DEF("DEF"),
  CR("CR"),
  RES("RES"),
  ACC("ACC")
}

@Immutable
data class LeaderSkill(
  val stat: LeaderStat,
  val percent: Int,
  val scope: LeaderScope
) {
  fun formatted(): String = "${scope.label} ${stat.label} +$percent%"

  fun appliesTo(mode: PvpMode): Boolean = when (scope) {
    LeaderScope.ALL -> true
    LeaderScope.ARENA -> mode == PvpMode.AO || mode == PvpMode.AD || mode == PvpMode.RTA
    LeaderScope.GUILD -> mode == PvpMode.SIEGE_3V3 || mode == PvpMode.SIEGE_4STAR || mode == PvpMode.WGB
  }
}

enum class PvpMode(
  val shortName: String,
  val fullName: String,
  val teamSize: Int,
  val maxStars: Int = 5,
  val isDefense: Boolean = false
) {
  AO("AO", "Arena Offense", 4, 5, false),
  AD("AD", "Arena Defense", 4, 5, true),
  RTA("RTA", "World Arena", 4, 5, false),
  SIEGE_3V3("Siege 3v3", "Guild Siege 5★", 3, 5, false),
  SIEGE_4STAR("Siege 4★", "Guild Siege 4★ Tower", 3, 4, false),
  WGB("WGB", "World Guild Battle", 3, 5, false)
}

enum class TeamStrategy(val label: String, val shortDesc: String) {
  AUTO("Auto Best", "Highest overall PvP synergy"),
  CLEAVE("Cleave", "Turn-1 strip, buff & AoE nuke"),
  BRUISER("Bruiser", "Sustain, cleansing & steady damage"),
  CONTROL("Control", "CC lockdown, resets & ATB control"),
  BOMB("Bomb", "Detonation & AoE pressure"),
  ANTI_CLEAVE("Anti-Cleave", "Cutters, revivers & mitigation")
}

@Immutable
data class Monster(
  val id: String,
  val name: String,
  val family: String,
  val element: Element,
  val stars: Int,
  val isSecondAwakened: Boolean = false,
  val isF2p: Boolean = false,
  val baseSpd: Int,
  val baseHp: Int,
  val baseAtk: Int,
  val baseDef: Int,
  val primaryRole: MonsterRole,
  val secondaryRole: MonsterRole? = null,
  val tags: Set<SkillTag>,
  val leaderSkill: LeaderSkill? = null,
  val recommendedRunes: String,
  val mainStats: String,
  val turnPriority: Int, // 1 = opener/strip/boost, 2 = setup/break/buff, 3 = nuker/cc, 4 = anchor/bruiser/support
  val boostPercent: Int = 0, // ATB push amount if booster (e.g., 30, 25, 20, 15)
  val strongModes: Set<PvpMode>,
  val synergyIds: Set<String> = emptySet(),
  val counterIds: Set<String> = emptySet(), // Monsters this unit counters well
  val summary: String,
  val pvpTier: Int = 3, // 1=D, 2=C, 3=B, 4=A, 5=S+
  val imageUrl: String? = null,
  val swarfarmId: Int? = null,
  val isFromLiveApi: Boolean = false
) {
  val allRoles: List<MonsterRole>
    get() = listOfNotNull(primaryRole, secondaryRole)

  val displayStars: String
    get() = if (isSecondAwakened) "2A ($stars★)" else "$stars★"
}

@Immutable
data class OwnedMonsterInfo(
  val monsterId: String,
  val customSpeed: Int? = null,
  val customRuneSet: String = "",
  val notes: String = ""
)

@Immutable
data class TurnOrderEntry(
  val order: Int,
  val monster: Monster,
  val roleTag: String,
  val recommendedMinSpd: Int,
  val userCustomSpd: Int?,
  val speedWarning: String? = null
)

@Immutable
data class CoverageItem(
  val label: String,
  val covered: Boolean,
  val isCritical: Boolean = false
)

@Immutable
data class TeamSuggestion(
  val id: String,
  val title: String,
  val archetype: TeamStrategy,
  val mode: PvpMode,
  val members: List<Monster>,
  val leader: Monster?,
  val score: Int, // 0..100
  val ownedCount: Int,
  val coverage: List<CoverageItem>,
  val strengths: List<String>,
  val warnings: List<String>,
  val turnOrder: List<TurnOrderEntry>,
  val counterNotes: List<String> = emptyList()
)

enum class AppThemeMode(val label: String) {
  DARK("Obsidian Dark"),
  LIGHT("Light"),
  SYSTEM("System")
}
