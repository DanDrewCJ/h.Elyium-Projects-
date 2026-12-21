package com.example.data.catalog

import com.example.data.model.Element
import com.example.data.model.LeaderScope
import com.example.data.model.LeaderSkill
import com.example.data.model.LeaderStat
import com.example.data.model.Monster
import com.example.data.model.MonsterRole
import com.example.data.model.PvpMode
import com.example.data.model.SkillTag

private val ALL_MODES = setOf(PvpMode.AO, PvpMode.AD, PvpMode.RTA, PvpMode.SIEGE_3V3, PvpMode.WGB)
private val SIEGE_ALL = setOf(PvpMode.SIEGE_3V3, PvpMode.SIEGE_4STAR, PvpMode.WGB)

internal val EXPANSION_NAT4_MONSTERS: List<Monster> = listOf(
  // ==================== FIRE NAT 4 / 3 / 2A ====================
  Monster(
    id = "baretta", name = "Baretta", family = "Sylph", element = Element.FIRE, stars = 4, isF2p = true,
    baseSpd = 105, baseHp = 11205, baseAtk = 681, baseDef = 549,
    primaryRole = MonsterRole.CONTROL, secondaryRole = null,
    tags = setOf(SkillTag.DOT, SkillTag.ATB_REDUCE),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 19, LeaderScope.ALL),
    recommendedRunes = "Despair / Will", mainStats = "SPD / HP / ACC", turnPriority = 2,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.AO),
    synergyIds = setOf("sath", "tatu", "thrain_2a", "tyron"),
    summary = "Fusion 19% universal SPD lead with AoE DOTs and single-target 100% ATB reset.", pvpTier = 3
  ),
  Monster(
    id = "kahli", name = "Kahli (2A)", family = "High Elemental", element = Element.FIRE, stars = 3, isSecondAwakened = true, isF2p = true,
    baseSpd = 102, baseHp = 8565, baseAtk = 878, baseDef = 494,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.IGNORE_DEF, SkillTag.ATK_BUFF, SkillTag.SPD_BUFF, SkillTag.INVINCIBLE),
    recommendedRunes = "Rage / Will", mainStats = "ATK / CD / ATK", turnPriority = 3,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("chloe", "kona", "teon", "triana", "odin", "covenant"),
    summary = "Self-ATK/SPD buff + Invincibility + massive Ignore DEF nuke on a cheap farmable 2A unit.", pvpTier = 4
  ),
  Monster(
    id = "colleen", name = "Colleen", family = "Harpu", element = Element.FIRE, stars = 2, isF2p = true,
    baseSpd = 106, baseHp = 10875, baseAtk = 461, baseDef = 472,
    primaryRole = MonsterRole.HEALER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.ATK_BUFF, SkillTag.HEAL, SkillTag.HEAL_BLOCK, SkillTag.SUSTAIN),
    recommendedRunes = "Violent / Revenge", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("bulldozer", "kaki", "lushen", "khmun"),
    summary = "Classic early-game F2P healer providing 3-turn ATK buff, team heal, and heal block.", pvpTier = 3
  ),
  Monster(
    id = "astar", name = "Astar", family = "Magic Knight", element = Element.FIRE, stars = 4,
    baseSpd = 101, baseHp = 9720, baseAtk = 801, baseDef = 549,
    primaryRole = MonsterRole.CLEAVE_DD, secondaryRole = MonsterRole.SNIPER,
    tags = setOf(SkillTag.SILENCE, SkillTag.HEAL_BLOCK),
    recommendedRunes = "Vampire / Blade", mainStats = "ATK / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("clara", "galleon", "raoq_2a", "verdehile"),
    summary = "Strong multi-hit Fire damage dealer scaling massively when attacking higher-HP targets.", pvpTier = 3
  ),
  Monster(
    id = "platy", name = "Platy", family = "Mermaid", element = Element.FIRE, stars = 4,
    baseSpd = 95, baseHp = 10710, baseAtk = 582, baseDef = 637,
    primaryRole = MonsterRole.REVIVER, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.REVIVE, SkillTag.HEAL, SkillTag.STUN, SkillTag.SILENCE, SkillTag.RESET, SkillTag.STRIP),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 3,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("khmun", "vigor_2a", "skogel", "carcano"),
    summary = "Revive + heal + S3 Stun/Silence/CD reset + S1 strip on one versatile Fire Mermaid.", pvpTier = 3
  ),
  Monster(
    id = "shihwa", name = "Shihwa", family = "Nine-tailed Fox", element = Element.FIRE, stars = 4,
    baseSpd = 102, baseHp = 9555, baseAtk = 823, baseDef = 549,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.BRAND, SkillTag.SLEEP, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.ATK, 40, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "ATK / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("kaki", "garo", "raoq_2a", "clara"),
    summary = "40% Fire ATK lead with multi-hit Brand and Vampire self-sustain.", pvpTier = 3
  ),
  Monster(
    id = "arnold", name = "Arnold", family = "Death Knight", element = Element.FIRE, stars = 4,
    baseSpd = 96, baseHp = 11700, baseAtk = 593, baseDef = 637,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.SNIPER,
    tags = setOf(SkillTag.IGNORE_DEF, SkillTag.HP_SCALE, SkillTag.HEAL_BLOCK, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.HP, 33, LeaderScope.ALL),
    recommendedRunes = "Violent / Destroy", mainStats = "HP / HP / HP", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("harmonia", "vigor_2a", "racuni", "khmun"),
    summary = "Classic HP bruiser whose Extortion steals 30% of max HP ignoring defense.", pvpTier = 3
  ),
  Monster(
    id = "hwa", name = "Hwa", family = "Rakshasa", element = Element.FIRE, stars = 4,
    baseSpd = 104, baseHp = 9720, baseAtk = 758, baseDef = 571,
    primaryRole = MonsterRole.CONTROL, secondaryRole = MonsterRole.SNIPER,
    tags = setOf(SkillTag.ATB_REDUCE, SkillTag.SLOW, SkillTag.SPD_SCALE),
    leaderSkill = LeaderSkill(LeaderStat.CR, 19, LeaderScope.ALL),
    recommendedRunes = "Swift / Will", mainStats = "SPD / CD / ATK", turnPriority = 2,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("verdehile", "loren", "fran", "raoq_2a"),
    summary = "Locks down single threats with consistent ATB pushback and SPD slow on every hit.", pvpTier = 3
  ),
  Monster(
    id = "trevor", name = "Trevor", family = "Neostone Fighter", element = Element.FIRE, stars = 4,
    baseSpd = 104, baseHp = 9390, baseAtk = 790, baseDef = 582,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.DMG_REDUCE, SkillTag.ATK_BUFF, SkillTag.CRIT_BUFF, SkillTag.SUSTAIN),
    recommendedRunes = "Vampire / Will", mainStats = "ATK / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("racuni", "triana", "khmun", "harmonia"),
    summary = "Deals exponentially more damage and takes less damage as his HP gets lower.", pvpTier = 3
  ),
  Monster(
    id = "lisa", name = "Lisa", family = "Neostone Agent", element = Element.FIRE, stars = 4,
    baseSpd = 104, baseHp = 10215, baseAtk = 648, baseDef = 626,
    primaryRole = MonsterRole.SUPPORT, secondaryRole = MonsterRole.STRIPPER,
    tags = setOf(SkillTag.CLEANSE, SkillTag.STRIP, SkillTag.GLANCING),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("raoq_2a", "verdehile", "khmun", "carcano"),
    summary = "Team cleanse + 2-ally team-up attack + S2 strip.", pvpTier = 3
  ),
  Monster(
    id = "ramagos_fire", name = "Malite", family = "Gargoyle", element = Element.FIRE, stars = 4,
    baseSpd = 98, baseHp = 10875, baseAtk = 549, baseDef = 714,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = MonsterRole.BRUISER,
    tags = setOf(SkillTag.DEF_SCALE, SkillTag.PROVOKE, SkillTag.REFLECT, SkillTag.ANTI_CLEAVE),
    recommendedRunes = "Destroy / Revenge", mainStats = "DEF / DEF / HP", turnPriority = 4,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("tractor", "windy", "lulu_2a", "racuni"),
    counterIds = setOf("carcano", "clara", "vigor_2a", "savannah"),
    summary = "Turns to stone reducing damage taken and reflects pure true damage—beloved Siege tank.", pvpTier = 4
  ),
  Monster(
    id = "kyle", name = "Kyle", family = "Dhalsim / Poison Master", element = Element.WATER, stars = 4,
    baseSpd = 101, baseHp = 9555, baseAtk = 823, baseDef = 549,
    primaryRole = MonsterRole.SNIPER, secondaryRole = null,
    tags = setOf(SkillTag.IGNORE_DEF, SkillTag.DEF_BREAK),
    recommendedRunes = "Rage / Blade", mainStats = "ATK / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("kona", "teon", "bastet", "adriana", "julie"),
    summary = "High-burst Water attacker capable of deleting Fire defenses cleanly.", pvpTier = 3
  ),

  // ==================== WATER NAT 4 / 3 / 2A ====================
  Monster(
    id = "lapis", name = "Lapis", family = "Magic Knight", element = Element.WATER, stars = 4, isF2p = true,
    baseSpd = 90, baseHp = 9885, baseAtk = 736, baseDef = 582,
    primaryRole = MonsterRole.CONTROL, secondaryRole = null,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.ATB_REDUCE, SkillTag.HEAL, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.ATK, 25, LeaderScope.ALL),
    recommendedRunes = "Despair / Revenge", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("fran", "loren", "verd", "verdehile"),
    summary = "Free starter AoE ATB pushback + DEF break + self-heal unit.", pvpTier = 3
  ),
  Monster(
    id = "icaru_2a", name = "Icaru (2A)", family = "Inugami", element = Element.WATER, stars = 3, isSecondAwakened = true, isF2p = true,
    baseSpd = 108, baseHp = 9390, baseAtk = 593, baseDef = 758,
    primaryRole = MonsterRole.DEF_BREAK, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.DEF_SCALE, SkillTag.REFLECT),
    recommendedRunes = "Determination / Guard", mainStats = "DEF / DEF / DEF", turnPriority = 2,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("verdehile", "raoq_2a", "astar", "kro_2a"),
    summary = "Drags up to 3 allies into a massive DEF-scaling Team Up burst with DEF break.", pvpTier = 3
  ),
  Monster(
    id = "emma", name = "Emma", family = "Neostone Agent", element = Element.WATER, stars = 4,
    baseSpd = 104, baseHp = 10545, baseAtk = 593, baseDef = 637,
    primaryRole = MonsterRole.HEALER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.DEF_BUFF, SkillTag.SHIELD, SkillTag.HEAL, SkillTag.STRIP, SkillTag.GLANCING, SkillTag.SUSTAIN),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("tractor", "copper", "bulldozer", "bolverk", "feng_yan"),
    summary = "Big team heal converting excess healing to shield + DEF buff + S2 strip.", pvpTier = 4
  ),
  Monster(
    id = "mihyang", name = "Mihyang", family = "Sky Dancer", element = Element.WATER, stars = 4,
    baseSpd = 101, baseHp = 10215, baseAtk = 780, baseDef = 582,
    primaryRole = MonsterRole.HEALER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.HEAL, SkillTag.CLEANSE, SkillTag.STRIP, SkillTag.GLANCING, SkillTag.SUSTAIN),
    recommendedRunes = "Violent / Will", mainStats = "SPD / ATK / HP", turnPriority = 2,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3),
    synergyIds = setOf("vigor_2a", "triana", "khmun", "carcano", "chloe"),
    summary = "Extends ally buffs by 1 turn, reduces debuffs, heals huge, and strips on S2.", pvpTier = 4
  ),
  Monster(
    id = "malaka", name = "Malaka", family = "Kobold Bomber", element = Element.WATER, stars = 4,
    baseSpd = 99, baseHp = 9060, baseAtk = 834, baseDef = 549,
    primaryRole = MonsterRole.BOMBER, secondaryRole = null,
    tags = setOf(SkillTag.BOMB, SkillTag.DEF_BREAK),
    recommendedRunes = "Fatal / Will", mainStats = "ATK / ATK / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_4STAR),
    synergyIds = setOf("seara", "tiana", "giana", "bastet", "adriana", "jeogun"),
    summary = "Classic AoE Bomber with +50% ACC built in and S3 AoE DEF break + ATK break.", pvpTier = 3
  ),
  Monster(
    id = "rigel", name = "Rigel", family = "Lich", element = Element.WATER, stars = 4,
    baseSpd = 96, baseHp = 9720, baseAtk = 758, baseDef = 604,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.DEF_BREAK,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.SLOW, SkillTag.FREEZE, SkillTag.ANTI_CLEAVE),
    recommendedRunes = "Violent / Destroy", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("riley", "khmun", "triana", "vigor_2a"),
    summary = "Immune to stun/sleep/freeze and counters hard against Fire/Wind CC teams.", pvpTier = 3
  ),
  Monster(
    id = "stella", name = "Stella", family = "Assassin", element = Element.WATER, stars = 4,
    baseSpd = 102, baseHp = 9225, baseAtk = 823, baseDef = 560,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.DEF_BREAK,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.BRAND, SkillTag.SILENCE, SkillTag.ATB_REDUCE, SkillTag.SPD_SCALE),
    recommendedRunes = "Swift / Blade", mainStats = "SPD / CD / ATK", turnPriority = 2,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("galleon", "bastet", "adriana", "bernard"),
    summary = "7-hit SPD-scaling sniper that brings DEF break, Brand, Silence, and ATB pushback.", pvpTier = 3
  ),
  Monster(
    id = "xiao_lin", name = "Xiao Lin", family = "Kung Fu Girl", element = Element.WATER, stars = 4,
    baseSpd = 102, baseHp = 9390, baseAtk = 812, baseDef = 571,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.REFLECT, SkillTag.ATB_REDUCE, SkillTag.SLOW),
    recommendedRunes = "Vampire / Revenge", mainStats = "ATK / CD / HP", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("riley", "loren", "fran", "khmun"),
    summary = "Hard-hitting counter attacker scaling dramatically with debuffs on the enemy.", pvpTier = 3
  ),
  Monster(
    id = "talc", name = "Talc", family = "Battle Mammoth", element = Element.WATER, stars = 3, isF2p = true,
    baseSpd = 99, baseHp = 10545, baseAtk = 428, baseDef = 626,
    primaryRole = MonsterRole.HEALER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.HEAL, SkillTag.DEF_BUFF, SkillTag.PROVOKE, SkillTag.DMG_REDUCE, SkillTag.SUSTAIN),
    recommendedRunes = "Destroy / Energy", mainStats = "HP / HP / HP", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("tractor", "windy", "racuni", "lulu_2a"),
    summary = "Super-budget Water tank reducing weak hits drastically while healing & DEF buffing.", pvpTier = 3
  ),
  Monster(
    id = "spectra_2a", name = "Spectra (2A)", family = "Griffon", element = Element.FIRE, stars = 3, isSecondAwakened = true, isF2p = true,
    baseSpd = 126, baseHp = 9555, baseAtk = 637, baseDef = 637,
    primaryRole = MonsterRole.CONTROL, secondaryRole = MonsterRole.SNIPER,
    tags = setOf(SkillTag.SLOW, SkillTag.ATB_REDUCE, SkillTag.HP_SCALE),
    recommendedRunes = "Swift / Blade", mainStats = "SPD / CD / HP", turnPriority = 1,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("loren", "fran", "tyron", "verdehile"),
    summary = "Fastest base SPD (126!) AoE Slow + ATB pushback with enemy max-HP scaling S2 nuke.", pvpTier = 4
  ),

  // ==================== WIND NAT 4 / 3 / 2A ====================
  Monster(
    id = "chasun", name = "Chasun", family = "Sky Dancer", element = Element.WIND, stars = 4,
    baseSpd = 101, baseHp = 10875, baseAtk = 549, baseDef = 626,
    primaryRole = MonsterRole.HEALER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.HEAL, SkillTag.ATK_BUFF, SkillTag.GLANCING, SkillTag.SUSTAIN),
    recommendedRunes = "Violent / Nemesis", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3),
    synergyIds = setOf("skogel", "feng_yan", "byungchul", "theomars", "tractor"),
    summary = "Iconic Fallen Blossoms healer that matches target's HP/ATB bypassing Heal Block!", pvpTier = 4
  ),
  Monster(
    id = "triana_wind_twin", name = "Melissa", family = "Chakram Dancer", element = Element.WIND, stars = 4,
    baseSpd = 103, baseHp = 9390, baseAtk = 834, baseDef = 549,
    primaryRole = MonsterRole.SNIPER, secondaryRole = null,
    tags = setOf(SkillTag.IGNORE_DEF, SkillTag.STRIP),
    recommendedRunes = "Violent / Blade", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("sabrina", "martina", "shaina", "zenobia"),
    summary = "Pierces invincibility/shields cleanly when paired with any Boomerang Warrior.", pvpTier = 3
  ),
  Monster(
    id = "zenobia", name = "Zenobia", family = "Boomerang Warrior", element = Element.WIND, stars = 4,
    baseSpd = 104, baseHp = 9555, baseAtk = 812, baseDef = 560,
    primaryRole = MonsterRole.CONTROL, secondaryRole = MonsterRole.DEF_BREAK,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.STUN),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 24, LeaderScope.GUILD),
    recommendedRunes = "Violent / Will", mainStats = "SPD / CD / ATK", turnPriority = 2,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("shaina", "martina", "sabrina", "triana"),
    summary = "24% Guild SPD lead twin extending debuffs & chaining hard CC stuns.", pvpTier = 4
  ),
  Monster(
    id = "yen", name = "Yen", family = "Rakshasa", element = Element.WIND, stars = 4,
    baseSpd = 104, baseHp = 9720, baseAtk = 790, baseDef = 571,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.SLOW, SkillTag.DOT, SkillTag.SPD_SCALE, SkillTag.ATB_REDUCE),
    recommendedRunes = "Violent / Will", mainStats = "SPD / CD / HP", turnPriority = 3,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("clara", "vigor_2a", "carcano", "khmun", "triana"),
    summary = "Built-in extra-turn passive stacks with Violent to take absurd chained turns in Siege.", pvpTier = 4
  ),
  Monster(
    id = "mellia", name = "Mellia", family = "Dryad", element = Element.WIND, stars = 4, isF2p = true,
    baseSpd = 102, baseHp = 10710, baseAtk = 593, baseDef = 626,
    primaryRole = MonsterRole.CONTROL, secondaryRole = null,
    tags = setOf(SkillTag.DOT, SkillTag.SLOW, SkillTag.ATB_REDUCE),
    recommendedRunes = "Despair / Will", mainStats = "SPD / HP / ACC", turnPriority = 2,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.AO),
    synergyIds = setOf("sath", "tatu", "rica", "nora", "amber"),
    summary = "Fusion-friendly queen of DOTs: passive stacks double DOTs and slows enemy ATB.", pvpTier = 4
  ),
  Monster(
    id = "hraesvelg", name = "Hraesvelg", family = "Barbaric King", element = Element.WIND, stars = 4,
    baseSpd = 104, baseHp = 10050, baseAtk = 736, baseDef = 593,
    primaryRole = MonsterRole.SUPPORT, secondaryRole = MonsterRole.BRUISER,
    tags = setOf(SkillTag.ATK_BUFF, SkillTag.SPD_BUFF, SkillTag.BRAND, SkillTag.HEAL, SkillTag.DOT),
    recommendedRunes = "Swift / Despair", mainStats = "SPD / CD / HP", turnPriority = 2,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3),
    synergyIds = setOf("lushen", "kaki", "skogel", "copper", "vigor_2a"),
    summary = "Team ATK + SPD buff + Brand + self-heal/speed ramp when S3 is on cooldown.", pvpTier = 4
  ),
  Monster(
    id = "orochi", name = "Orochi", family = "Ninja", element = Element.WIND, stars = 4,
    baseSpd = 107, baseHp = 9720, baseAtk = 790, baseDef = 516,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.DOT, SkillTag.ATB_REDUCE, SkillTag.SPD_SCALE),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 30, LeaderScope.ALL),
    recommendedRunes = "Swift / Blade", mainStats = "SPD / CD / ATK", turnPriority = 2,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("bernard", "lushen", "megan", "imesety", "sath"),
    summary = "30% Wind SPD lead for fast Siege speed-contests with 6-hit DOT burst.", pvpTier = 4
  ),
  Monster(
    id = "ramagos_2a", name = "Ramagos (2A)", family = "Warbear", element = Element.WIND, stars = 2, isSecondAwakened = true, isF2p = true,
    baseSpd = 102, baseHp = 11370, baseAtk = 461, baseDef = 604,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = MonsterRole.SNIPER,
    tags = setOf(SkillTag.IGNORE_DEF, SkillTag.HEAL, SkillTag.SUSTAIN, SkillTag.ANTI_CLEAVE),
    recommendedRunes = "Vampire / Energy", mainStats = "HP / HP / HP", turnPriority = 4,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("racuni", "lulu_2a", "riley", "harmonia"),
    summary = "Soaks Fire hits and executes an enemy with pure Clean Shot true damage equal to missing HP.", pvpTier = 4
  ),
  Monster(
    id = "naomi_2a", name = "Naomi (2A)", family = "Martial Cat", element = Element.WIND, stars = 3, isSecondAwakened = true, isF2p = true,
    baseSpd = 119, baseHp = 9555, baseAtk = 714, baseDef = 549,
    primaryRole = MonsterRole.SNIPER, secondaryRole = null,
    tags = setOf(SkillTag.STUN, SkillTag.ATB_REDUCE, SkillTag.BRAND),
    recommendedRunes = "Vampire / Blade", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("loren", "fran", "galleon", "vigor_2a"),
    summary = "Auto-crits any debuffed target (needs 0% CR on runes!) for massive 2A damage.", pvpTier = 3
  ),
  Monster(
    id = "fria", name = "Fria", family = "Sylphid", element = Element.FIRE, stars = 4,
    baseSpd = 104, baseHp = 9720, baseAtk = 725, baseDef = 560,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = MonsterRole.HEALER,
    tags = setOf(SkillTag.HEAL, SkillTag.CLEANSE, SkillTag.ANTI_CLEAVE),
    recommendedRunes = "Despair / Will", mainStats = "ATK / ATK / ATK", turnPriority = 4,
    strongModes = setOf(PvpMode.AD),
    synergyIds = setOf("psamathe", "camilla", "rina", "byungchul"),
    summary = "Full-heals & cleanses entire team to 100% HP immediately when defeated—classic stall AD trap.", pvpTier = 3
  ),

  // ==================== LIGHT NAT 4 / 3 / 2A ====================
  Monster(
    id = "belladeon_2a", name = "Belladeon (2A)", family = "Inugami", element = Element.LIGHT, stars = 3, isSecondAwakened = true, isF2p = true,
    baseSpd = 108, baseHp = 10545, baseAtk = 516, baseDef = 714,
    primaryRole = MonsterRole.HEALER, secondaryRole = MonsterRole.STRIPPER,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.STRIP, SkillTag.ATB_BOOST, SkillTag.HEAL, SkillTag.ATB_REDUCE),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 2, boostPercent = 30,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3),
    synergyIds = setOf("fran", "loren", "verd", "verdehile", "tesarion", "raoq_2a"),
    summary = "Classic F2P Swiss-army knife: S1 DEF break, S2 Strip + pushback, S3 Team Heal + 30% ATB boost!", pvpTier = 4
  ),
  Monster(
    id = "darion_2a", name = "Darion (2A)", family = "Vagabond", element = Element.LIGHT, stars = 3, isSecondAwakened = true, isF2p = true,
    baseSpd = 98, baseHp = 11205, baseAtk = 505, baseDef = 615,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = MonsterRole.DEF_BREAK,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.DMG_REDUCE, SkillTag.ANTI_CLEAVE, SkillTag.HP_SCALE),
    recommendedRunes = "Destroy / Revenge", mainStats = "HP / HP / HP", turnPriority = 3,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("riley", "lulu_2a", "byungchul", "tractor", "windy", "kinki"),
    summary = "Reduces ALL damage teammates take by 20% while landing reliable S1 DEF breaks.", pvpTier = 4
  ),
  Monster(
    id = "gemini", name = "Gemini", family = "Brownie Magician", element = Element.LIGHT, stars = 4,
    baseSpd = 106, baseHp = 9720, baseAtk = 714, baseDef = 582,
    primaryRole = MonsterRole.STRIPPER, secondaryRole = MonsterRole.DEF_BREAK,
    tags = setOf(SkillTag.STRIP, SkillTag.DEF_BREAK, SkillTag.STUN),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 19, LeaderScope.ALL),
    recommendedRunes = "Despair / Will", mainStats = "SPD / HP / ACC", turnPriority = 1,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.AO, PvpMode.RTA),
    synergyIds = setOf("orion", "galleon", "kaki", "leah", "garo", "susano", "savannah"),
    summary = "19% universal SPD lead + AoE Strip AND DEF Break on the same turn (no Will rune on Gemini!).", pvpTier = 4
  ),
  Monster(
    id = "halphas", name = "Halphas", family = "Lich", element = Element.LIGHT, stars = 4,
    baseSpd = 96, baseHp = 10545, baseAtk = 681, baseDef = 637,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = MonsterRole.BRUISER,
    tags = setOf(SkillTag.INVINCIBLE, SkillTag.HEAL, SkillTag.ANTI_CLEAVE, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.HP, 33, LeaderScope.ALL),
    recommendedRunes = "Despair / Will", mainStats = "HP / HP / HP", turnPriority = 4,
    strongModes = setOf(PvpMode.AD, PvpMode.SIEGE_4STAR),
    synergyIds = setOf("camilla", "vanessa", "byungchul", "molly", "triana"),
    counterIds = setOf("lushen", "psamathe", "poseidon"),
    summary = "Grants self Invincibility below 50% HP and drains enemies—forces a stripper or block-buffs!", pvpTier = 4
  ),
  Monster(
    id = "tablo", name = "Tablo", family = "Dice Magician", element = Element.LIGHT, stars = 4,
    baseSpd = 102, baseHp = 9885, baseAtk = 714, baseDef = 593,
    primaryRole = MonsterRole.BOOSTER, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.ATB_BOOST, SkillTag.SPD_BUFF, SkillTag.ATB_REDUCE, SkillTag.STUN),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 24, LeaderScope.ARENA),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / HP", turnPriority = 2, boostPercent = 100,
    strongModes = setOf(PvpMode.RTA, PvpMode.SIEGE_4STAR, PvpMode.AO),
    synergyIds = setOf("jamire", "sonia", "claire", "masha", "bastet", "adriana"),
    summary = "24% Arena SPD lead that resets ALL ATB bars to 0, grants team SPD buff, and chains Jamire!", pvpTier = 5
  ),
  Monster(
    id = "amduat", name = "Amduat", family = "Horus", element = Element.DARK, stars = 4,
    baseSpd = 102, baseHp = 10215, baseAtk = 681, baseDef = 615,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.ATB_BOOST, SkillTag.ATB_REDUCE, SkillTag.SLOW, SkillTag.STUN, SkillTag.PASSIVE_CUT, SkillTag.ANTI_CLEAVE),
    recommendedRunes = "Despair / Will", mainStats = "SPD / HP / HP", turnPriority = 4,
    strongModes = setOf(PvpMode.AD, PvpMode.RTA, PvpMode.SIEGE_4STAR),
    synergyIds = setOf("psamathe", "vanessa", "byungchul", "camilla", "clara"),
    counterIds = setOf("tiana", "bastet", "bernard", "kabilla", "lushen"),
    summary = "Gains 25% ATB every time an enemy moves—cuts right between openers and nukers with Despair stuns.", pvpTier = 4
  ),
  Monster(
    id = "iliana", name = "Illianna", family = "Neostone Agent", element = Element.LIGHT, stars = 4,
    baseSpd = 104, baseHp = 10545, baseAtk = 593, baseDef = 648,
    primaryRole = MonsterRole.SUPPORT, secondaryRole = MonsterRole.BOOSTER,
    tags = setOf(SkillTag.INVINCIBLE, SkillTag.CLEANSE, SkillTag.ATB_BOOST, SkillTag.SHIELD, SkillTag.STRIP),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / HP", turnPriority = 2, boostPercent = 100,
    strongModes = SIEGE_ALL + PvpMode.RTA,
    synergyIds = setOf("tablo", "lushen", "katarina", "sonia", "claire", "dominic"),
    summary = "Grants team Shield + target Invincibility + 100% ATB Resurge + cleanse.", pvpTier = 4
  ),
  Monster(
    id = "iona", name = "Iona", family = "Epikion Priest", element = Element.LIGHT, stars = 4,
    baseSpd = 96, baseHp = 11535, baseAtk = 494, baseDef = 626,
    primaryRole = MonsterRole.REVIVER, secondaryRole = MonsterRole.HEALER,
    tags = setOf(SkillTag.REVIVE, SkillTag.HEAL, SkillTag.DEF_BUFF, SkillTag.SUSTAIN),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 4,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("kinki", "carcano", "byungchul", "feng_yan", "perna"),
    summary = "Revives allies with 60% HP AND 3-turn DEF buff—classic Siege stall reviver.", pvpTier = 4
  ),
  Monster(
    id = "tosi", name = "Tosi", family = "Samurai", element = Element.LIGHT, stars = 4,
    baseSpd = 102, baseHp = 9555, baseAtk = 890, baseDef = 527,
    primaryRole = MonsterRole.CLEAVE_DD, secondaryRole = null,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.IGNORE_DEF),
    recommendedRunes = "Rage / Will", mainStats = "ATK / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_4STAR),
    synergyIds = setOf("tiana", "galleon", "chiwu", "deborah", "wolyung"),
    summary = "Neutral-element Light Samurai nuke dealing massive AoE damage with +25% vs debuffed foes.", pvpTier = 4
  ),
  Monster(
    id = "sige", name = "Sige", family = "Samurai", element = Element.DARK, stars = 4,
    baseSpd = 102, baseHp = 9555, baseAtk = 900, baseDef = 516,
    primaryRole = MonsterRole.CLEAVE_DD, secondaryRole = null,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.IGNORE_DEF),
    recommendedRunes = "Rage / Will", mainStats = "ATK / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_4STAR),
    synergyIds = setOf("tiana", "galleon", "chiwu", "deborah", "nephthys"),
    summary = "Huge Dark Samurai AoE cleave damage bypassing elemental glancing.", pvpTier = 4
  ),

  // ==================== DARK NAT 4 / 3 / 2A ====================
  Monster(
    id = "kro_2a", name = "Kro (2A)", family = "Inugami", element = Element.DARK, stars = 3, isSecondAwakened = true, isF2p = true,
    baseSpd = 108, baseHp = 9390, baseAtk = 769, baseDef = 571,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.DEF_BREAK,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.BRAND, SkillTag.DOT),
    recommendedRunes = "Rage / Blade", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("loren", "fran", "raoq_2a", "icaru_2a"),
    summary = "Applies Brand + DEF break and explodes targets with +50% damage per debuff.", pvpTier = 3
  ),
  Monster(
    id = "dias", name = "Dias", family = "Death Knight", element = Element.DARK, stars = 4,
    baseSpd = 96, baseHp = 11370, baseAtk = 582, baseDef = 659,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = null,
    tags = setOf(SkillTag.DMG_REDUCE, SkillTag.DEF_BREAK, SkillTag.HEAL_BLOCK, SkillTag.ANTI_CLEAVE),
    leaderSkill = LeaderSkill(LeaderStat.RES, 30, LeaderScope.ALL),
    recommendedRunes = "Destroy / Revenge", mainStats = "HP / HP / HP", turnPriority = 4,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("lulu_2a", "riley", "kinki", "tractor", "windy"),
    summary = "Reduces ally damage taken & crit chance taken while offering DEF break and Heal Block.", pvpTier = 4
  ),
  Monster(
    id = "grego", name = "Grego", family = "Lich", element = Element.DARK, stars = 4,
    baseSpd = 96, baseHp = 10215, baseAtk = 725, baseDef = 615,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.DMG_REDUCE, SkillTag.DEF_BREAK, SkillTag.SLOW, SkillTag.ANTI_CLEAVE),
    recommendedRunes = "Violent / Destroy", mainStats = "SPD / CD / HP", turnPriority = 3,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("nana", "vanessa", "triana", "byungchul", "molly"),
    summary = "Halves incoming damage permanently while stacking +250% bonus damage as units fall.", pvpTier = 4
  ),
  Monster(
    id = "truffle", name = "Truffle", family = "Choco Knight", element = Element.DARK, stars = 4,
    baseSpd = 105, baseHp = 10380, baseAtk = 681, baseDef = 637,
    primaryRole = MonsterRole.DEF_BREAK, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.ATB_REDUCE, SkillTag.SLOW, SkillTag.STRIP),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / ACC", turnPriority = 2,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3),
    synergyIds = setOf("tiana", "chiwu", "leah", "kaki", "wolyung", "poseidon"),
    summary = "Irresistible AoE DEF break + ATB pushback—top LD4 setup alternative to Galleon!", pvpTier = 5
  ),
  Monster(
    id = "ongyouki", name = "Ongyouki", family = "Onimusha", element = Element.DARK, stars = 5,
    baseSpd = 97, baseHp = 11205, baseAtk = 823, baseDef = 615,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.CLEAVE_DD,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.DMG_REDUCE, SkillTag.SUSTAIN, SkillTag.ANTI_CLEAVE),
    leaderSkill = LeaderSkill(LeaderStat.ATK, 38, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / ATK / HP", turnPriority = 3,
    strongModes = ALL_MODES,
    synergyIds = setOf("tiana", "galleon", "riley", "aaliyah", "nephthys", "maximilian"),
    counterIds = setOf("camilla", "ragdoll", "artamiel", "kinki", "miho_2a"),
    summary = "Dark Onimusha LD5: cannot crit, massive damage reduction, and terrifying AoE DEF-scaled bursts.", pvpTier = 5
  ),
  Monster(
    id = "varus_2a", name = "Varus (2A)", family = "Griffon", element = Element.DARK, stars = 3, isSecondAwakened = true, isF2p = true,
    baseSpd = 111, baseHp = 10215, baseAtk = 582, baseDef = 681,
    primaryRole = MonsterRole.CONTROL, secondaryRole = MonsterRole.BRUISER,
    tags = setOf(SkillTag.STUN, SkillTag.DEF_BREAK, SkillTag.SUSTAIN),
    recommendedRunes = "Violent / Revenge", mainStats = "SPD / CR / HP", turnPriority = 2,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("fran", "loren", "riley", "khmun"),
    summary = "Guaranteed S1 stun on crits with +50% passive DEF and built-in lifesteal sustain.", pvpTier = 3
  ),
  Monster(
    id = "seren", name = "Seren", family = "Harpu", element = Element.DARK, stars = 3, isF2p = true,
    baseSpd = 106, baseHp = 9060, baseAtk = 681, baseDef = 494,
    primaryRole = MonsterRole.SNIPER, secondaryRole = null,
    tags = setOf(SkillTag.HEAL_BLOCK, SkillTag.STUN),
    recommendedRunes = "Rage / Blade", mainStats = "ATK / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("fran", "loren", "khmun"),
    summary = "Budget multi-hit Dark attacker with Heal Block and S3 burst.", pvpTier = 2
  ),
  Monster(
    id = "aria", name = "Aria", family = "Succubus", element = Element.LIGHT, stars = 4,
    baseSpd = 106, baseHp = 10545, baseAtk = 648, baseDef = 626,
    primaryRole = MonsterRole.CONTROL, secondaryRole = null,
    tags = setOf(SkillTag.SLEEP, SkillTag.SLOW, SkillTag.GLANCING, SkillTag.HEAL_BLOCK),
    recommendedRunes = "Despair / Will", mainStats = "SPD / HP / ACC", turnPriority = 2,
    strongModes = setOf(PvpMode.SIEGE_4STAR),
    synergyIds = setOf("clara", "gemini", "tyron", "rica"),
    summary = "AoE Slow + Glancing + S1 Sleep cycle machine for 4★ lockdown offenses.", pvpTier = 3
  ),
  Monster(
    id = "brig", name = "Brig", family = "Pirate Captain", element = Element.LIGHT, stars = 4,
    baseSpd = 108, baseHp = 9720, baseAtk = 780, baseDef = 549,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.DEF_BREAK,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.BUFF_BLOCK, SkillTag.ATB_REDUCE),
    leaderSkill = LeaderSkill(LeaderStat.ATK, 33, LeaderScope.GUILD),
    recommendedRunes = "Rage / Will", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("gemini", "clara", "galleon", "adriana"),
    summary = "33% Guild ATK lead with DEF break, ATK break, and Block Buffs on S3.", pvpTier = 3
  ),
  Monster(
    id = "luna", name = "Luna", family = "Pierret", element = Element.DARK, stars = 4,
    baseSpd = 103, baseHp = 9390, baseAtk = 856, baseDef = 549,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.STRIPPER,
    tags = setOf(SkillTag.STRIP, SkillTag.ATB_REDUCE, SkillTag.HP_SCALE),
    recommendedRunes = "Rage / Blade", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.AO),
    synergyIds = setOf("galleon", "tiana", "bastet", "adriana"),
    summary = "Max-HP scaling nuke with full ATB refill at max HP and S2 strip.", pvpTier = 4
  ),
  Monster(
    id = "magnum", name = "Magnum", family = "Sniper Mk.I", element = Element.LIGHT, stars = 4,
    baseSpd = 98, baseHp = 9720, baseAtk = 790, baseDef = 582,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.IGNORE_DEF, SkillTag.ATB_BOOST, SkillTag.ANTI_CLEAVE),
    recommendedRunes = "Rage / Will", mainStats = "ATK / CD / ATK", turnPriority = 4,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("triana", "khmun", "carcano", "molly"),
    summary = "Gains bonus ATB whenever an enemy gets buffed and fires devastating Ignore DEF shots.", pvpTier = 4
  ),
  Monster(
    id = "isabelle", name = "Isabelle", family = "Assassin", element = Element.DARK, stars = 4,
    baseSpd = 102, baseHp = 9225, baseAtk = 856, baseDef = 549,
    primaryRole = MonsterRole.SNIPER, secondaryRole = null,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.ATK_BUFF, SkillTag.CRIT_BUFF),
    recommendedRunes = "Rage / Will", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3),
    synergyIds = setOf("bastet", "adriana", "galleon", "clara", "gemini"),
    summary = "Self-buffs ATK + CR then chains consecutive resets every time she scores a kill!", pvpTier = 4
  )
)
