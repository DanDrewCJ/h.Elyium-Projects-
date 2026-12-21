package com.example.data.catalog

import com.example.data.model.Element
import com.example.data.model.LeaderScope
import com.example.data.model.LeaderSkill
import com.example.data.model.LeaderStat
import com.example.data.model.Monster
import com.example.data.model.MonsterRole
import com.example.data.model.PvpMode
import com.example.data.model.SkillTag

private val SIEGE_ALL = setOf(PvpMode.SIEGE_3V3, PvpMode.SIEGE_4STAR, PvpMode.WGB)

internal val EXTRA_PVP_MONSTERS: List<Monster> = listOf(
  Monster(
    id = "theomars", name = "Theomars", family = "Ifrit", element = Element.WATER, stars = 5, isF2p = true,
    baseSpd = 100, baseHp = 10875, baseAtk = 823, baseDef = 593,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.BRUISER,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.SPD_SCALE, SkillTag.ANTI_CLEAVE, SkillTag.DOT),
    leaderSkill = LeaderSkill(LeaderStat.CR, 24, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_3V3, PvpMode.WGB, PvpMode.AD, PvpMode.RTA),
    synergyIds = setOf("clara", "savannah", "chandra", "chilling", "riley", "khmun"),
    summary = "Always hits with elemental advantage and survives fatal blow with 1-turn Endure.", pvpTier = 4
  ),
  Monster(
    id = "elsharion", name = "Elsharion", family = "Ifrit", element = Element.LIGHT, stars = 5, isF2p = true,
    baseSpd = 100, baseHp = 10545, baseAtk = 834, baseDef = 615,
    primaryRole = MonsterRole.STRIPPER, secondaryRole = MonsterRole.BRUISER,
    tags = setOf(SkillTag.STRIP, SkillTag.DEF_BREAK, SkillTag.SPD_SCALE, SkillTag.DOT),
    leaderSkill = LeaderSkill(LeaderStat.ATK, 33, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / CD / HP", turnPriority = 2,
    strongModes = setOf(PvpMode.SIEGE_3V3, PvpMode.WGB, PvpMode.RTA),
    synergyIds = setOf("riley", "fran", "chandra", "theomars", "woosa"),
    counterIds = setOf("woosa", "velajuel", "chloe", "riley", "aaliyah", "rakan", "kinki"),
    summary = "F2P Ancient Coin legend: steals a buff on every attack and distributes it to the whole team.", pvpTier = 4
  ),
  Monster(
    id = "diana", name = "Diana", family = "Unicorn", element = Element.WIND, stars = 5,
    baseSpd = 100, baseHp = 11370, baseAtk = 692, baseDef = 692,
    primaryRole = MonsterRole.STRIPPER, secondaryRole = MonsterRole.BRUISER,
    tags = setOf(SkillTag.STRIP, SkillTag.ATB_BOOST, SkillTag.SHIELD, SkillTag.DOT),
    leaderSkill = LeaderSkill(LeaderStat.HP, 33, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / CR / HP", turnPriority = 3,
    strongModes = setOf(PvpMode.RTA, PvpMode.SIEGE_3V3, PvpMode.WGB),
    synergyIds = setOf("leo", "verd", "helena", "riley", "racuni"),
    counterIds = setOf("woosa", "chandra", "mo_long", "miles", "camilla", "abellio"),
    summary = "Endless turn-cycling Wind unicorn: gains ATB when allies are hit and strips/nukes on 100% CR.", pvpTier = 5
  ),
  Monster(
    id = "hathor", name = "Hathor", family = "Desert Queen", element = Element.WIND, stars = 5,
    baseSpd = 99, baseHp = 11370, baseAtk = 659, baseDef = 703,
    primaryRole = MonsterRole.CONTROL, secondaryRole = MonsterRole.STRIPPER,
    tags = setOf(SkillTag.SLEEP, SkillTag.ATB_REDUCE, SkillTag.STRIP, SkillTag.GLANCING),
    leaderSkill = LeaderSkill(LeaderStat.RES, 41, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / ACC", turnPriority = 2,
    strongModes = setOf(PvpMode.RTA, PvpMode.SIEGE_3V3),
    synergyIds = setOf("ganymede", "seara", "daphnis", "ethna", "moore"),
    summary = "2-turn AoE Sleep + 75% ATB pushback—lets you dismantle enemies one by one safely.", pvpTier = 4
  ),
  Monster(
    id = "jeogun", name = "Jeogun", family = "Art Master", element = Element.FIRE, stars = 5,
    baseSpd = 103, baseHp = 10380, baseAtk = 714, baseDef = 681,
    primaryRole = MonsterRole.STRIPPER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.STRIP, SkillTag.ATK_BUFF, SkillTag.SPD_BUFF, SkillTag.ATB_BOOST),
    leaderSkill = LeaderSkill(LeaderStat.ATK, 38, LeaderScope.ALL),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / ACC", turnPriority = 1, boostPercent = 15,
    strongModes = setOf(PvpMode.RTA, PvpMode.AO, PvpMode.SIEGE_3V3),
    synergyIds = setOf("seara", "john", "liebli", "savannah", "kaki", "cheongpung"),
    summary = "AoE strip + Scroll Trap (removes 1 enemy!) + team ATK/SPD buff + 15% ATB boost.", pvpTier = 4
  ),
  Monster(
    id = "john", name = "John", family = "Sky Surfer", element = Element.FIRE, stars = 5,
    baseSpd = 105, baseHp = 10545, baseAtk = 812, baseDef = 615,
    primaryRole = MonsterRole.BOMBER, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.BOMB, SkillTag.STUN, SkillTag.SILENCE, SkillTag.ATB_BOOST),
    leaderSkill = LeaderSkill(LeaderStat.ATK, 33, LeaderScope.ARENA),
    recommendedRunes = "Violent / Will", mainStats = "SPD / ATK / HP", turnPriority = 3,
    strongModes = setOf(PvpMode.AO, PvpMode.RTA, PvpMode.SIEGE_3V3),
    synergyIds = setOf("seara", "tiana", "giana", "jeogun", "bastet", "liebli"),
    counterIds = setOf("kinki", "camilla", "byungchul", "molly"),
    summary = "AoE bomber who also silences & traps cooldowns, bypassing glancing/passives with bombs.", pvpTier = 4
  ),
  Monster(
    id = "katarina", name = "Katarina", family = "Valkyrja", element = Element.WIND, stars = 5, isF2p = true,
    baseSpd = 116, baseHp = 11205, baseAtk = 801, baseDef = 626,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.CLEAVE_DD,
    tags = setOf(SkillTag.IGNORE_DEF, SkillTag.INVINCIBLE),
    leaderSkill = LeaderSkill(LeaderStat.RES, 55, LeaderScope.ARENA),
    recommendedRunes = "Rage / Will", mainStats = "ATK / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_3V3, PvpMode.WGB),
    synergyIds = setOf("chloe", "jamire", "adriana", "bastet", "louise"),
    summary = "Fusion nuke queen: fires 3 random Ignore-DEF Sword of Discharge bolts under Invincibility.", pvpTier = 3
  ),
  Monster(
    id = "chow", name = "Chow", family = "Dragon Knight", element = Element.WATER, stars = 5,
    baseSpd = 100, baseHp = 11850, baseAtk = 725, baseDef = 648,
    primaryRole = MonsterRole.BRUISER, secondaryRole = null,
    tags = setOf(SkillTag.CLEANSE, SkillTag.HEAL, SkillTag.HP_SCALE, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.DEF, 50, LeaderScope.ALL),
    recommendedRunes = "Violent / Destroy", mainStats = "SPD / CD / HP", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_3V3, PvpMode.WGB, PvpMode.RTA),
    synergyIds = setOf("riley", "aaliyah", "racuni", "chandra"),
    summary = "Self-cleanses 1 debuff and heals 15% every turn with high HP-scaling Justice hits.", pvpTier = 4
  ),
  Monster(
    id = "taor", name = "Taor", family = "Chimera", element = Element.WATER, stars = 5,
    baseSpd = 95, baseHp = 9885, baseAtk = 911, baseDef = 571,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.CLEAVE_DD,
    tags = setOf(SkillTag.SPD_SCALE, SkillTag.SPD_BUFF, SkillTag.FREEZE, SkillTag.SLOW),
    leaderSkill = LeaderSkill(LeaderStat.HP, 50, LeaderScope.ALL),
    recommendedRunes = "Swift / Blade", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_3V3, PvpMode.WGB, PvpMode.AO),
    synergyIds = setOf("bastet", "adriana", "galleon", "tiana"),
    summary = "Crushing Squall bursts down tanky Fire units while S3 freezes primary target and slows all.", pvpTier = 4
  ),
  Monster(
    id = "lagmaron", name = "Lagmaron", family = "Chimera", element = Element.WIND, stars = 5,
    baseSpd = 110, baseHp = 10545, baseAtk = 823, baseDef = 615,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.SPD_SCALE, SkillTag.SPD_BUFF, SkillTag.STUN, SkillTag.ATB_REDUCE),
    leaderSkill = LeaderSkill(LeaderStat.HP, 50, LeaderScope.ALL),
    recommendedRunes = "Swift / Blade", mainStats = "SPD / CD / ATK", turnPriority = 2,
    strongModes = setOf(PvpMode.SIEGE_3V3, PvpMode.WGB, PvpMode.AO),
    synergyIds = setOf("adriana", "bastet", "galleon", "tiana"),
    summary = "110 base SPD Squall nuker paired with an AoE Stun + ATB pushback S3.", pvpTier = 4
  ),
  Monster(
    id = "christina", name = "Christina", family = "Cannon Girl", element = Element.WIND, stars = 5,
    baseSpd = 101, baseHp = 9720, baseAtk = 856, baseDef = 604,
    primaryRole = MonsterRole.CLEAVE_DD, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.ANTI_CLEAVE, SkillTag.THREAT),
    leaderSkill = LeaderSkill(LeaderStat.ATK, 38, LeaderScope.ALL),
    recommendedRunes = "Shield / Will", mainStats = "ATK / CD / ATK", turnPriority = 4,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_3V3),
    synergyIds = setOf("leo", "galleon", "tiana", "delphoi", "riley"),
    summary = "Turn-2 cleave goddess: passive stacks +200% damage whenever allies are attacked.", pvpTier = 4
  ),
  Monster(
    id = "garo", name = "Garo", family = "Ninja", element = Element.FIRE, stars = 4,
    baseSpd = 107, baseHp = 9060, baseAtk = 812, baseDef = 549,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = MonsterRole.SNIPER,
    tags = setOf(SkillTag.PASSIVE_CUT, SkillTag.STUN, SkillTag.ATB_BOOST, SkillTag.ANTI_CLEAVE),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 30, LeaderScope.ALL),
    recommendedRunes = "Vampire / Nemesis", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = SIEGE_ALL + PvpMode.RTA,
    synergyIds = setOf("draco", "orion", "khmun", "racuni", "verdehile"),
    counterIds = setOf("lushen", "savannah", "kaki"),
    summary = "30% Fire SPD lead with lethal-hit negation passive (50% ATB boost)—solos single-hit teams.", pvpTier = 4
  ),
  Monster(
    id = "susano", name = "Susano", family = "Ninja", element = Element.WATER, stars = 4, isF2p = true,
    baseSpd = 107, baseHp = 9225, baseAtk = 911, baseDef = 472,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.SPD_SCALE, SkillTag.ATB_REDUCE),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 30, LeaderScope.ALL),
    recommendedRunes = "Vampire / Will", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("orion", "chilling", "garo", "bastet", "adriana"),
    summary = "30% Water SPD lead with built-in +50% RES & anti-crit passive for fast 4★ Siege teams.", pvpTier = 4
  ),
  Monster(
    id = "bulldozer", name = "Bulldozer", family = "Frankenstein", element = Element.FIRE, stars = 3, isF2p = true,
    baseSpd = 98, baseHp = 9555, baseAtk = 461, baseDef = 681,
    primaryRole = MonsterRole.SNIPER, secondaryRole = null,
    tags = setOf(SkillTag.IGNORE_DEF, SkillTag.DEF_SCALE, SkillTag.STUN),
    recommendedRunes = "Rage / Will", mainStats = "DEF / CD / DEF", turnPriority = 3,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("imesety", "copper", "delphoi", "olivia", "racuni"),
    summary = "Iconic DEF-scaling Ignore-DEF sniper—pairs with Imesety to delete Wind/Light tanks.", pvpTier = 4
  ),
  Monster(
    id = "olivia", name = "Olivia", family = "Neostone Agent", element = Element.WIND, stars = 4,
    baseSpd = 104, baseHp = 10380, baseAtk = 593, baseDef = 648,
    primaryRole = MonsterRole.SUPPORT, secondaryRole = MonsterRole.BOOSTER,
    tags = setOf(SkillTag.DEF_BUFF, SkillTag.CLEANSE, SkillTag.ATB_BOOST, SkillTag.GLANCING, SkillTag.ATB_REDUCE),
    leaderSkill = LeaderSkill(LeaderStat.DEF, 33, LeaderScope.GUILD),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / DEF", turnPriority = 2, boostPercent = 100,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("copper", "bulldozer", "racuni", "feng_yan", "tractor"),
    summary = "33% Guild DEF lead, team DEF buff, Resurge + cleanse, and S3 ATB pushback.", pvpTier = 4
  ),
  Monster(
    id = "covenant", name = "Covenant", family = "Sniper Mk.I", element = Element.WATER, stars = 4,
    baseSpd = 98, baseHp = 9555, baseAtk = 801, baseDef = 571,
    primaryRole = MonsterRole.SNIPER, secondaryRole = null,
    tags = setOf(SkillTag.IGNORE_DEF, SkillTag.THREAT),
    recommendedRunes = "Rage / Will", mainStats = "ATK / CD / ATK", turnPriority = 3,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("kona", "teon", "bastet", "adriana", "khmun"),
    summary = "Single-shot Ignore DEF sniper that deletes high-DEF/HP threats like Carcano, Khmun, and Fire tanks.", pvpTier = 4
  ),
  Monster(
    id = "sabrina", name = "Sabrina", family = "Boomerang Warrior", element = Element.WATER, stars = 4,
    baseSpd = 104, baseHp = 9720, baseAtk = 801, baseDef = 582,
    primaryRole = MonsterRole.DEF_BREAK, secondaryRole = MonsterRole.CLEAVE_DD,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.BUFF_BLOCK, SkillTag.HEAL_BLOCK, SkillTag.DMG_REDUCE),
    recommendedRunes = "Violent / Will", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("shaina", "martina", "triana", "galleon"),
    summary = "Twin passive grants +35% damage vs buffed foes and reduces incoming damage by 35%.", pvpTier = 4
  ),
  Monster(
    id = "tatu", name = "Tatu (2A)", family = "Pixie", element = Element.FIRE, stars = 2, isSecondAwakened = true, isF2p = true,
    baseSpd = 111, baseHp = 9720, baseAtk = 659, baseDef = 582,
    primaryRole = MonsterRole.CLEAVE_DD, secondaryRole = null,
    tags = setOf(SkillTag.DOT, SkillTag.IGNORE_DEF),
    recommendedRunes = "Will / Shield", mainStats = "SPD / HP / HP", turnPriority = 4,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_4STAR),
    synergyIds = setOf("sath", "rica", "nora", "thrain_2a", "amber"),
    summary = "Detonates every DOT across the entire enemy team simultaneously for instant wipes.", pvpTier = 4
  )
)
