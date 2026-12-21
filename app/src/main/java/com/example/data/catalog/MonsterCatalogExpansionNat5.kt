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
private val ARENA_MODES = setOf(PvpMode.AO, PvpMode.AD, PvpMode.RTA)
private val GUILD_MODES = setOf(PvpMode.SIEGE_3V3, PvpMode.WGB)

internal val EXPANSION_NAT5_MONSTERS: List<Monster> = listOf(
  // ==================== FIRE NAT 5 EXPANSION ====================
  Monster(
    id = "bael", name = "Bael", family = "Demon", element = Element.FIRE, stars = 5,
    baseSpd = 97, baseHp = 9885, baseAtk = 878, baseDef = 593,
    primaryRole = MonsterRole.CLEAVE_DD, secondaryRole = null,
    tags = setOf(SkillTag.DOT, SkillTag.IGNORE_DEF),
    leaderSkill = LeaderSkill(LeaderStat.ATK, 38, LeaderScope.ALL),
    recommendedRunes = "Rage / Will", mainStats = "ATK / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_3V3),
    synergyIds = setOf("tiana", "galleon", "chiwu", "rica", "nora"),
    summary = "Always hits with elemental advantage on S3 and leaves strong DOTs for cleave follow-up.", pvpTier = 3
  ),
  Monster(
    id = "baleygr", name = "Baleygr", family = "Lightning Emperor", element = Element.FIRE, stars = 5, isF2p = true,
    baseSpd = 102, baseHp = 9885, baseAtk = 823, baseDef = 637,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.CLEAVE_DD,
    tags = setOf(SkillTag.STRIP, SkillTag.ATK_BUFF, SkillTag.THREAT),
    leaderSkill = LeaderSkill(LeaderStat.CR, 38, LeaderScope.ALL),
    recommendedRunes = "Rage / Will", mainStats = "ATK / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_3V3, PvpMode.WGB, PvpMode.AO),
    synergyIds = setOf("fran", "riley", "bastet", "adriana", "khmun"),
    summary = "Fusion nuke monster that gains Knowledge stacks from buffs and strips on S1.", pvpTier = 3
  ),
  Monster(
    id = "brandia", name = "Brandia", family = "Polar Queen", element = Element.FIRE, stars = 5,
    baseSpd = 96, baseHp = 10380, baseAtk = 823, baseDef = 615,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.SHIELD, SkillTag.SLEEP, SkillTag.GLANCING),
    leaderSkill = LeaderSkill(LeaderStat.HP, 44, LeaderScope.ARENA),
    recommendedRunes = "Violent / Will", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_3V3, PvpMode.WGB),
    synergyIds = setOf("galleon", "nora", "rica", "nephthys"),
    summary = "Huge debuff-scaling single-target nuke with team shield + S2 glancing/ATK break.", pvpTier = 3
  ),
  Monster(
    id = "coco", name = "Coco", family = "Mage", element = Element.FIRE, stars = 5,
    baseSpd = 98, baseHp = 10215, baseAtk = 845, baseDef = 604,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.BRUISER,
    tags = setOf(SkillTag.IGNORE_DEF, SkillTag.DMG_REDUCE, SkillTag.ANTI_CLEAVE),
    leaderSkill = LeaderSkill(LeaderStat.ATK, 38, LeaderScope.ALL),
    recommendedRunes = "Vampire / Will", mainStats = "ATK / HP / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_3V3, PvpMode.WGB, PvpMode.RTA),
    synergyIds = setOf("riley", "aaliyah", "racuni", "triana", "leo"),
    counterIds = setOf("feng_yan", "byungchul", "kinki", "camilla"),
    summary = "Fires pure fixed-damage orbs ignoring defense & glancing while tanking with passive shields.", pvpTier = 4
  ),
  Monster(
    id = "giou", name = "Giou", family = "Onmyouji", element = Element.FIRE, stars = 5,
    baseSpd = 103, baseHp = 11205, baseAtk = 681, baseDef = 681,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.STRIP, SkillTag.ATB_BOOST, SkillTag.PASSIVE_CUT, SkillTag.ANTI_CLEAVE, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.RES, 41, LeaderScope.ALL),
    recommendedRunes = "Despair / Will", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = setOf(PvpMode.RTA, PvpMode.SIEGE_3V3, PvpMode.WGB),
    synergyIds = setOf("chandra", "nora", "riley", "byungchul", "karnal"),
    counterIds = setOf("oliver", "woosa", "riley", "masha", "sagar"),
    summary = "Suppresses enemies so they take heavy damage whenever casting non-S1 skills.", pvpTier = 4
  ),
  Monster(
    id = "ren", name = "Ren", family = "Shadowcaster", element = Element.FIRE, stars = 5,
    baseSpd = 108, baseHp = 10710, baseAtk = 725, baseDef = 637,
    primaryRole = MonsterRole.CONTROL, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.PROVOKE, SkillTag.THREAT, SkillTag.ATB_REDUCE, SkillTag.RESET),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 24, LeaderScope.ARENA),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / ACC", turnPriority = 1,
    strongModes = ARENA_MODES,
    synergyIds = setOf("oliver", "masha", "shizuka", "savannah"),
    summary = "Fast 108 base SPD 24% Arena lead with S3 Threat + AoE Provoke disruption.", pvpTier = 4
  ),
  Monster(
    id = "ophelia", name = "Ophelia", family = "Paladin", element = Element.FIRE, stars = 5,
    baseSpd = 102, baseHp = 11370, baseAtk = 681, baseDef = 681,
    primaryRole = MonsterRole.SUPPORT, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.THREAT, SkillTag.SHIELD, SkillTag.INVINCIBLE, SkillTag.IMMUNITY, SkillTag.STUN),
    leaderSkill = LeaderSkill(LeaderStat.HP, 44, LeaderScope.GUILD),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / HP", turnPriority = 1,
    strongModes = GUILD_MODES,
    synergyIds = setOf("theo", "theomars", "tractor", "taranys", "chandra", "miles"),
    summary = "44% Guild HP lead that shields herself & forces all enemy single-target hits onto her via Threat.", pvpTier = 4
  ),
  Monster(
    id = "alice_pudding", name = "Lucia", family = "Pudding Princess", element = Element.FIRE, stars = 5,
    baseSpd = 104, baseHp = 11040, baseAtk = 681, baseDef = 659,
    primaryRole = MonsterRole.HEALER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.HEAL, SkillTag.SHIELD, SkillTag.IMMUNITY, SkillTag.CLEANSE, SkillTag.OBLIVION),
    leaderSkill = LeaderSkill(LeaderStat.HP, 33, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = GUILD_MODES + PvpMode.RTA,
    synergyIds = setOf("bolverk", "feng_yan", "byungchul", "dominic"),
    summary = "Provides thick shield, heals, and Oblivion pressure to enable sustained bruiser offenses.", pvpTier = 4
  ),
  Monster(
    id = "kashmir", name = "Kashmir", family = "Striker", element = Element.FIRE, stars = 5,
    baseSpd = 104, baseHp = 9720, baseAtk = 856, baseDef = 604,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.DEF_BREAK,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.BRAND, SkillTag.IGNORE_DEF),
    leaderSkill = LeaderSkill(LeaderStat.ATK, 38, LeaderScope.ALL),
    recommendedRunes = "Rage / Will", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = GUILD_MODES + PvpMode.RTA,
    synergyIds = setOf("adriana", "bastet", "claire", "sonia"),
    summary = "Strips, DEF breaks, and Brands on a single target before nuking hard with Ignore DEF.", pvpTier = 4
  ),
  Monster(
    id = "fire_indra", name = "Ramesh", family = "Indra", element = Element.FIRE, stars = 5,
    baseSpd = 100, baseHp = 11040, baseAtk = 714, baseDef = 670,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.HEAL, SkillTag.DEF_BREAK, SkillTag.DESTROY, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.HP, 33, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 3,
    strongModes = GUILD_MODES + PvpMode.RTA,
    synergyIds = setOf("riley", "aaliyah", "byungchul", "racuni"),
    summary = "Versatile Thunderer-stance Fire bruiser with strong sustain, healing, and multi-turn pressure.", pvpTier = 4
  ),
  Monster(
    id = "fire_hacker", name = "51R-E", family = "Hacker", element = Element.FIRE, stars = 5,
    baseSpd = 105, baseHp = 10710, baseAtk = 747, baseDef = 626,
    primaryRole = MonsterRole.CONTROL, secondaryRole = MonsterRole.STRIPPER,
    tags = setOf(SkillTag.STRIP, SkillTag.DEF_BREAK, SkillTag.OBLIVION, SkillTag.HEAL_BLOCK),
    leaderSkill = LeaderSkill(LeaderStat.CR, 24, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / ACC", turnPriority = 2,
    strongModes = setOf(PvpMode.RTA, PvpMode.SIEGE_3V3, PvpMode.WGB),
    synergyIds = setOf("oliver", "masha", "sagar", "chandra"),
    summary = "High-utility disruptor combining buff removal with debuff stacking and control.", pvpTier = 4
  ),
  Monster(
    id = "fire_dokkaebi", name = "Taesang", family = "Dokkaebi Lord", element = Element.FIRE, stars = 5,
    baseSpd = 98, baseHp = 11700, baseAtk = 703, baseDef = 670,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.STUN, SkillTag.DEF_BREAK, SkillTag.HP_SCALE, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.HP, 44, LeaderScope.GUILD),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 3,
    strongModes = GUILD_MODES + PvpMode.RTA,
    synergyIds = setOf("byungchul", "camilla", "riley", "chandra"),
    summary = "Durable HP-scaling Fire bruiser with 44% Guild HP lead and strong turn-by-turn CC.", pvpTier = 4
  ),
  Monster(
    id = "fire_twin_angels", name = "Tomoe / Twin Angels", family = "Twin Angels", element = Element.FIRE, stars = 5,
    baseSpd = 114, baseHp = 10545, baseAtk = 747, baseDef = 648,
    primaryRole = MonsterRole.STRIPPER, secondaryRole = MonsterRole.BOOSTER,
    tags = setOf(SkillTag.STRIP, SkillTag.ATK_BUFF, SkillTag.DEF_BREAK, SkillTag.ATB_BOOST),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 24, LeaderScope.ARENA),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / ACC", turnPriority = 1, boostPercent = 20,
    strongModes = ARENA_MODES,
    synergyIds = setOf("leah", "kaki", "savannah", "claire", "sonia"),
    summary = "114 base SPD 24% Arena lead hybrid opener that strips and boosts offense teams.", pvpTier = 4
  ),
  Monster(
    id = "tomoe", name = "Tomoe", family = "Onmyouji", element = Element.FIRE, stars = 5,
    baseSpd = 103, baseHp = 10875, baseAtk = 714, baseDef = 681,
    primaryRole = MonsterRole.CONTROL, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.DOT, SkillTag.STUN, SkillTag.ATB_REDUCE, SkillTag.SILENCE),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 24, LeaderScope.ALL),
    recommendedRunes = "Despair / Will", mainStats = "SPD / HP / ACC", turnPriority = 2,
    strongModes = setOf(PvpMode.RTA, PvpMode.AO, PvpMode.SIEGE_3V3),
    synergyIds = setOf("nora", "rica", "amber", "haegang", "sath"),
    summary = "Universal 24% SPD lead that spreads ALL debuffs from one target across the whole enemy team.", pvpTier = 5
  ),
  Monster(
    id = "parjanya", name = "Parjanya", family = "Indra", element = Element.WATER, stars = 5,
    baseSpd = 100, baseHp = 11535, baseAtk = 681, baseDef = 681,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.STRIP, SkillTag.PROVOKE, SkillTag.SLOW, SkillTag.ATB_REDUCE, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.DEF, 33, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 3,
    strongModes = ALL_MODES,
    synergyIds = setOf("chandra", "velajuel", "byungchul", "sagar", "riley"),
    summary = "S-tier Water bruiser/disruptor: constantly strips, slows, and provokes enemies in Thunderer stance.", pvpTier = 5
  ),

  // ==================== WATER NAT 5 EXPANSION ====================
  Monster(
    id = "ariel", name = "Ariel", family = "Archangel", element = Element.WATER, stars = 5,
    baseSpd = 95, baseHp = 11040, baseAtk = 615, baseDef = 758,
    primaryRole = MonsterRole.HEALER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.HEAL, SkillTag.CLEANSE, SkillTag.ATB_BOOST, SkillTag.STRIP, SkillTag.PASSIVE_CUT, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.HP, 50, LeaderScope.ALL),
    recommendedRunes = "Nemesis / Nemesis / Will", mainStats = "SPD / HP / HP", turnPriority = 4, boostPercent = 20,
    strongModes = setOf(PvpMode.AD, PvpMode.SIEGE_3V3, PvpMode.WGB),
    synergyIds = setOf("camilla", "byungchul", "abellio", "vanessa", "bolverk"),
    counterIds = setOf("lushen", "psamathe", "poseidon"),
    summary = "Double-Nemesis cut healer that refills team HP to full after taking cleave damage.", pvpTier = 4
  ),
  Monster(
    id = "praha", name = "Praha", family = "Oracle", element = Element.WATER, stars = 5,
    baseSpd = 100, baseHp = 11370, baseAtk = 725, baseDef = 681,
    primaryRole = MonsterRole.STRIPPER, secondaryRole = MonsterRole.HEALER,
    tags = setOf(SkillTag.STRIP, SkillTag.HEAL, SkillTag.DOT, SkillTag.SLEEP),
    leaderSkill = LeaderSkill(LeaderStat.RES, 41, LeaderScope.ALL),
    recommendedRunes = "Despair / Nemesis", mainStats = "SPD / HP / HP", turnPriority = 1,
    strongModes = ALL_MODES,
    synergyIds = setOf("juno", "camilla", "byungchul", "karnal", "vanessa"),
    counterIds = setOf("woosa", "chloe", "riley", "aaliyah"),
    summary = "AoE strip + huge 60% team heal (puts self to sleep) + classic AD anti-cleave threat.", pvpTier = 4
  ),
  Monster(
    id = "amelia", name = "Amelia", family = "Unicorn", element = Element.WATER, stars = 5,
    baseSpd = 100, baseHp = 11370, baseAtk = 681, baseDef = 692,
    primaryRole = MonsterRole.SUPPORT, secondaryRole = MonsterRole.HEALER,
    tags = setOf(SkillTag.CLEANSE, SkillTag.IMMUNITY, SkillTag.DEF_BUFF, SkillTag.SHIELD, SkillTag.FREEZE),
    leaderSkill = LeaderSkill(LeaderStat.HP, 33, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = GUILD_MODES + PvpMode.RTA,
    synergyIds = setOf("feng_yan", "bolverk", "mo_long", "byungchul", "aaliyah"),
    summary = "Perpetual Immunity + Cleanse + DEF buff every turn in human form.", pvpTier = 4
  ),
  Monster(
    id = "beth", name = "Beth", family = "Hell Lady", element = Element.WATER, stars = 5,
    baseSpd = 104, baseHp = 10215, baseAtk = 834, baseDef = 604,
    primaryRole = MonsterRole.CLEAVE_DD, secondaryRole = MonsterRole.DEF_BREAK,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.DESTROY, SkillTag.HEAL_BLOCK, SkillTag.DOT),
    leaderSkill = LeaderSkill(LeaderStat.HP, 44, LeaderScope.ARENA),
    recommendedRunes = "Rage / Will", mainStats = "SPD / CD / ATK", turnPriority = 2,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_3V3),
    synergyIds = setOf("tiana", "galleon", "kaki", "poseidon", "borgnine"),
    summary = "AoE DEF break + Destroy + Heal Block cleave setup & finisher.", pvpTier = 4
  ),
  Monster(
    id = "barbara", name = "Barbara", family = "Beast Rider", element = Element.WATER, stars = 5,
    baseSpd = 109, baseHp = 10215, baseAtk = 812, baseDef = 604,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.STRIPPER,
    tags = setOf(SkillTag.STRIP, SkillTag.ATB_BOOST, SkillTag.DEF_BREAK, SkillTag.SPD_SCALE, SkillTag.REVIVE),
    leaderSkill = LeaderSkill(LeaderStat.ATK, 33, LeaderScope.ALL),
    recommendedRunes = "Swift / Will", mainStats = "SPD / CD / ATK", turnPriority = 1, boostPercent = 20,
    strongModes = setOf(PvpMode.RTA, PvpMode.SIEGE_3V3, PvpMode.WGB),
    synergyIds = setOf("oliver", "masha", "savannah", "chandra", "miles"),
    summary = "Fast single-target stripper/snipe opener that boosts team ATB and dismounts for a second life.", pvpTier = 4
  ),
  Monster(
    id = "shi_hou", name = "Shi Hou", family = "Monkey King", element = Element.WATER, stars = 5,
    baseSpd = 115, baseHp = 10050, baseAtk = 812, baseDef = 626,
    primaryRole = MonsterRole.STRIPPER, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.STRIP, SkillTag.STUN, SkillTag.INVINCIBLE, SkillTag.IMMUNITY, SkillTag.ATB_REDUCE),
    leaderSkill = LeaderSkill(LeaderStat.ATK, 33, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / CD / ATK", turnPriority = 1,
    strongModes = setOf(PvpMode.RTA, PvpMode.SIEGE_3V3, PvpMode.WGB),
    synergyIds = setOf("oliver", "masha", "chandra", "miles", "shizuka"),
    summary = "115 base SPD strip + stun + self-Invincibility/Immunity tempo menace.", pvpTier = 4
  ),
  Monster(
    id = "sigmarus", name = "Sigmarus", family = "Phoenix", element = Element.WATER, stars = 5, isF2p = true,
    baseSpd = 94, baseHp = 9720, baseAtk = 911, baseDef = 549,
    primaryRole = MonsterRole.CLEAVE_DD, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.FREEZE, SkillTag.HP_SCALE),
    leaderSkill = LeaderSkill(LeaderStat.HP, 44, LeaderScope.ALL),
    recommendedRunes = "Rage / Blade", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_3V3),
    synergyIds = setOf("galleon", "tiana", "bastet", "fran", "loren"),
    summary = "Accessible fusion Water nuker with AoE Freeze + enemy max-HP scaling cleave damage.", pvpTier = 3
  ),
  Monster(
    id = "liam", name = "Liam", family = "Weapon Master", element = Element.WATER, stars = 5,
    baseSpd = 100, baseHp = 10215, baseAtk = 834, baseDef = 604,
    primaryRole = MonsterRole.SNIPER, secondaryRole = null,
    tags = setOf(SkillTag.BRAND, SkillTag.ATB_BOOST, SkillTag.ANTI_REVIVE),
    leaderSkill = LeaderSkill(LeaderStat.CR, 24, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = GUILD_MODES + PvpMode.RTA,
    synergyIds = setOf("riley", "bastet", "adriana", "galleon"),
    summary = "Executes low-HP targets ignoring death-prevention passives and splashes hard.", pvpTier = 4
  ),
  Monster(
    id = "manon", name = "Manon", family = "Macaron Guard", element = Element.WATER, stars = 5,
    baseSpd = 98, baseHp = 11370, baseAtk = 659, baseDef = 714,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.DEF_BUFF, SkillTag.DMG_REDUCE, SkillTag.REFLECT, SkillTag.STUN, SkillTag.ANTI_CLEAVE),
    leaderSkill = LeaderSkill(LeaderStat.DEF, 44, LeaderScope.GUILD),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / DEF", turnPriority = 3,
    strongModes = ALL_MODES,
    synergyIds = setOf("camilla", "byungchul", "vanessa", "feng_yan", "abellio"),
    summary = "Gives team DEF buff + passive chance to parry ANY incoming attack and counter-stun!", pvpTier = 5
  ),
  Monster(
    id = "lamiella", name = "Lamiella", family = "Specter Princess", element = Element.WATER, stars = 5,
    baseSpd = 103, baseHp = 11040, baseAtk = 725, baseDef = 659,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.STRIP, SkillTag.HEAL, SkillTag.SUSTAIN, SkillTag.DMG_REDUCE, SkillTag.DEF_BREAK),
    leaderSkill = LeaderSkill(LeaderStat.HP, 33, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 3,
    strongModes = ALL_MODES,
    synergyIds = setOf("chandra", "byungchul", "camilla", "oliver", "vanessa"),
    summary = "Strong sustained Water bruiser with debuff synergy, soul energy pressure, and durability.", pvpTier = 4
  ),
  Monster(
    id = "minato", name = "Minato", family = "Shadowcaster", element = Element.WATER, stars = 5,
    baseSpd = 108, baseHp = 10380, baseAtk = 769, baseDef = 626,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.REFLECT, SkillTag.ANTI_CLEAVE, SkillTag.SUSTAIN, SkillTag.THREAT),
    leaderSkill = LeaderSkill(LeaderStat.CR, 24, LeaderScope.ALL),
    recommendedRunes = "Vampire / Will", mainStats = "SPD / CD / HP", turnPriority = 3,
    strongModes = setOf(PvpMode.RTA, PvpMode.SIEGE_3V3, PvpMode.WGB),
    synergyIds = setOf("riley", "chandra", "vanessa", "racuni"),
    counterIds = setOf("lushen", "savannah", "kaki"),
    summary = "Enters Shadow state dodging single-target lethal blows and striking back with guaranteed counters.", pvpTier = 4
  ),
  Monster(
    id = "water_dokkaebi", name = "Soha / Byeongcheol", family = "Dokkaebi Lord", element = Element.WATER, stars = 5,
    baseSpd = 98, baseHp = 11535, baseAtk = 703, baseDef = 670,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.DMG_REDUCE, SkillTag.HP_SCALE, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.DEF, 44, LeaderScope.GUILD),
    recommendedRunes = "Violent / Destroy", mainStats = "SPD / HP / HP", turnPriority = 3,
    strongModes = GUILD_MODES + PvpMode.RTA,
    synergyIds = setOf("byungchul", "camilla", "aaliyah", "riley"),
    summary = "Tanky Water bruiser with strong passive mitigation and sustained Guild defense pressure.", pvpTier = 4
  ),

  // ==================== WIND NAT 5 EXPANSION ====================
  Monster(
    id = "charlotte", name = "Charlotte", family = "Occult Girl", element = Element.WIND, stars = 5,
    baseSpd = 105, baseHp = 10380, baseAtk = 780, baseDef = 626,
    primaryRole = MonsterRole.CONTROL, secondaryRole = MonsterRole.CLEAVE_DD,
    tags = setOf(SkillTag.ATB_REDUCE, SkillTag.ATB_BOOST, SkillTag.SLOW, SkillTag.GLANCING, SkillTag.STUN),
    leaderSkill = LeaderSkill(LeaderStat.CR, 38, LeaderScope.ALL),
    recommendedRunes = "Despair / Will", mainStats = "SPD / HP / ATK", turnPriority = 2, boostPercent = 20,
    strongModes = setOf(PvpMode.RTA, PvpMode.AO, PvpMode.SIEGE_3V3),
    synergyIds = setOf("cheongpung", "haegang", "moore", "tiana", "rica"),
    summary = "AoE ATB pushback + ally ATB boost + Glancing/Slow cycling monster.", pvpTier = 4
  ),
  Monster(
    id = "eladriel", name = "Eladriel", family = "Archangel", element = Element.WIND, stars = 5,
    baseSpd = 95, baseHp = 11205, baseAtk = 615, baseDef = 758,
    primaryRole = MonsterRole.REVIVER, secondaryRole = MonsterRole.HEALER,
    tags = setOf(SkillTag.REVIVE, SkillTag.HEAL, SkillTag.STRIP, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.HP, 50, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 4,
    strongModes = GUILD_MODES + PvpMode.AD,
    synergyIds = setOf("feng_yan", "byungchul", "perna", "camilla", "taranys"),
    summary = "50% Wind HP lead with massive full-team heal and reliable single-target revive + S1 strip.", pvpTier = 4
  ),
  Monster(
    id = "odin", name = "Odin", family = "Lightning Emperor", element = Element.WIND, stars = 5,
    baseSpd = 102, baseHp = 10215, baseAtk = 823, baseDef = 626,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.REVIVER,
    tags = setOf(SkillTag.IGNORE_DEF, SkillTag.REVIVE, SkillTag.THREAT),
    leaderSkill = LeaderSkill(LeaderStat.DEF, 44, LeaderScope.GUILD),
    recommendedRunes = "Rage / Will", mainStats = "ATK / CD / ATK", turnPriority = 3,
    strongModes = GUILD_MODES + PvpMode.AO,
    synergyIds = setOf("bastet", "adriana", "khmun", "riley", "fran", "amduat"),
    summary = "Deletes any target with 5-Knowledge Ignore DEF nuke and self-revives with 44% Guild DEF lead.", pvpTier = 5
  ),
  Monster(
    id = "teshar", name = "Teshar", family = "Phoenix", element = Element.WIND, stars = 5,
    baseSpd = 114, baseHp = 9060, baseAtk = 1098, baseDef = 505,
    primaryRole = MonsterRole.CLEAVE_DD, secondaryRole = null,
    tags = setOf(SkillTag.STUN, SkillTag.THREAT),
    leaderSkill = LeaderSkill(LeaderStat.CR, 33, LeaderScope.ALL),
    recommendedRunes = "Rage / Blade", mainStats = "ATK / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.AO),
    synergyIds = setOf("tiana", "galleon", "prilea", "kona", "teon"),
    summary = "Highest base ATK in the game (1098) for overwhelming AoE cleave damage.", pvpTier = 3
  ),
  Monster(
    id = "angela", name = "Angela", family = "Pudding Princess", element = Element.WIND, stars = 5,
    baseSpd = 104, baseHp = 11535, baseAtk = 637, baseDef = 681,
    primaryRole = MonsterRole.HEALER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.HEAL, SkillTag.SHIELD, SkillTag.CLEANSE, SkillTag.IMMUNITY, SkillTag.SUSTAIN, SkillTag.OBLIVION),
    leaderSkill = LeaderSkill(LeaderStat.HP, 33, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = ALL_MODES,
    synergyIds = setOf("feng_yan", "byungchul", "dominic", "bolverk", "leo"),
    summary = "Passive massive team healing + shields every turn while carrying S2 Oblivion.", pvpTier = 5
  ),
  Monster(
    id = "zen", name = "Zen", family = "Shadowcaster", element = Element.WIND, stars = 5,
    baseSpd = 108, baseHp = 10875, baseAtk = 714, baseDef = 648,
    primaryRole = MonsterRole.STRIPPER, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.STRIP, SkillTag.STUN, SkillTag.ATB_REDUCE, SkillTag.DEF_BREAK),
    leaderSkill = LeaderSkill(LeaderStat.ACC, 41, LeaderScope.ALL),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / ACC", turnPriority = 1,
    strongModes = ARENA_MODES,
    synergyIds = setOf("chiwu", "savannah", "leah", "kaki", "oliver"),
    summary = "Fast AoE disruptor that strips and triggers bizarre AI turn-scrambling chaos.", pvpTier = 4
  ),
  Monster(
    id = "smicer", name = "Smicer", family = "Puppeteer", element = Element.WIND, stars = 5,
    baseSpd = 105, baseHp = 11040, baseAtk = 714, baseDef = 659,
    primaryRole = MonsterRole.CONTROL, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.STRIP, SkillTag.STUN, SkillTag.SILENCE, SkillTag.ATB_REDUCE, SkillTag.PASSIVE_CUT),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 24, LeaderScope.ARENA),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = setOf(PvpMode.RTA, PvpMode.SIEGE_3V3, PvpMode.WGB),
    synergyIds = setOf("oliver", "masha", "sagar", "chandra", "haegang"),
    summary = "24% Arena SPD lead anti-CC puppeteer that bounces debuffs & pushes back enemies.", pvpTier = 4
  ),
  Monster(
    id = "layla", name = "Layla", family = "Twin Angels", element = Element.WIND, stars = 5,
    baseSpd = 114, baseHp = 10710, baseAtk = 725, baseDef = 659,
    primaryRole = MonsterRole.CONTROL, secondaryRole = MonsterRole.STRIPPER,
    tags = setOf(SkillTag.STRIP, SkillTag.DOT, SkillTag.SILENCE, SkillTag.HEAL_BLOCK, SkillTag.ATB_BOOST),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 24, LeaderScope.ARENA),
    recommendedRunes = "Despair / Will", mainStats = "SPD / HP / ACC", turnPriority = 1,
    strongModes = setOf(PvpMode.RTA, PvpMode.AO, PvpMode.SIEGE_3V3),
    synergyIds = setOf("amber", "nora", "haegang", "rica", "tomoe"),
    summary = "S-tier debuff storm: cycles AoE strip, silence, heal block, and DOTs with 114 base SPD.", pvpTier = 5
  ),
  Monster(
    id = "zibala", name = "Zibala", family = "Puppeteer", element = Element.WATER, stars = 5,
    baseSpd = 105, baseHp = 11040, baseAtk = 714, baseDef = 659,
    primaryRole = MonsterRole.CONTROL, secondaryRole = MonsterRole.BOOSTER,
    tags = setOf(SkillTag.STRIP, SkillTag.ATB_BOOST, SkillTag.STUN, SkillTag.RESET),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 24, LeaderScope.ARENA),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / ACC", turnPriority = 1, boostPercent = 20,
    strongModes = setOf(PvpMode.RTA, PvpMode.SIEGE_3V3, PvpMode.WGB),
    synergyIds = setOf("oliver", "masha", "sagar", "sonia", "miles"),
    summary = "Meta RTA powerhouse: strips, resets skills, AoE stuns, AND resurges allies with cooldown reduction.", pvpTier = 5
  ),
  Monster(
    id = "talisman", name = "Talisman", family = "Striker", element = Element.LIGHT, stars = 5,
    baseSpd = 104, baseHp = 9885, baseAtk = 856, baseDef = 604,
    primaryRole = MonsterRole.CLEAVE_DD, secondaryRole = null,
    tags = setOf(SkillTag.ATK_BUFF, SkillTag.ATB_BOOST, SkillTag.IGNORE_DEF),
    leaderSkill = LeaderSkill(LeaderStat.ATK, 38, LeaderScope.ALL),
    recommendedRunes = "Rage / Will", mainStats = "ATK / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.AO, PvpMode.RTA, PvpMode.SIEGE_3V3),
    synergyIds = setOf("tiana", "galleon", "chiwu", "nephthys", "wolyung"),
    summary = "Top LD5 cleave finisher: gains instant turn & self-ATK buff after landing a kill on S3.", pvpTier = 5
  ),

  // ==================== LIGHT & DARK NAT 5 EXPANSION ====================
  Monster(
    id = "yeonghong", name = "Yeonhong", family = "Sky Dancer", element = Element.LIGHT, stars = 5,
    baseSpd = 101, baseHp = 10875, baseAtk = 769, baseDef = 637,
    primaryRole = MonsterRole.BOOSTER, secondaryRole = MonsterRole.HEALER,
    tags = setOf(SkillTag.ATB_BOOST, SkillTag.HEAL, SkillTag.STRIP, SkillTag.GLANCING),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 28, LeaderScope.ARENA),
    recommendedRunes = "Swift / Violent", mainStats = "SPD / HP / HP", turnPriority = 1, boostPercent = 100,
    strongModes = ALL_MODES,
    synergyIds = setOf("giana", "oliver", "masha", "miles", "veronica", "ragdoll"),
    summary = "100% ATB + 2-turn cooldown reduction + full heal S3 with strip S2—iconic LD5 goddess.", pvpTier = 5
  ),
  Monster(
    id = "wedjat", name = "Wedjat", family = "Horus", element = Element.LIGHT, stars = 5,
    baseSpd = 102, baseHp = 10545, baseAtk = 681, baseDef = 681,
    primaryRole = MonsterRole.BOOSTER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.ATB_BOOST, SkillTag.ATK_BUFF, SkillTag.DEF_BUFF, SkillTag.CRIT_BUFF, SkillTag.ANTI_CLEAVE),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 24, LeaderScope.ARENA),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / HP", turnPriority = 1, boostPercent = 15,
    strongModes = ALL_MODES,
    synergyIds = setOf("sonia", "claire", "miles", "oliver", "byungchul", "nana"),
    summary = "24% Arena SPD lead that passively boosts team ATB every single turn and buffs team ATK/DEF.", pvpTier = 5
  ),
  Monster(
    id = "narsha", name = "Narsha", family = "Beast Rider", element = Element.LIGHT, stars = 5,
    baseSpd = 109, baseHp = 10380, baseAtk = 823, baseDef = 604,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.STRIPPER,
    tags = setOf(SkillTag.STRIP, SkillTag.DEF_BREAK, SkillTag.SPD_SCALE, SkillTag.IMMUNITY, SkillTag.REVIVE),
    leaderSkill = LeaderSkill(LeaderStat.CR, 24, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / CD / ATK", turnPriority = 2,
    strongModes = ALL_MODES,
    synergyIds = setOf("oliver", "masha", "miles", "shizuka", "vanessa"),
    summary = "Self-Immunity + SPD scaling strip + DEF break bruiser with a second dismounted life.", pvpTier = 5
  ),
  Monster(
    id = "oberon", name = "Oberon", family = "Fairy King", element = Element.LIGHT, stars = 5,
    baseSpd = 98, baseHp = 9720, baseAtk = 834, baseDef = 659,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.IGNORE_DEF, SkillTag.INVINCIBLE, SkillTag.RESET),
    leaderSkill = LeaderSkill(LeaderStat.ATK, 33, LeaderScope.ARENA),
    recommendedRunes = "Rage / Will", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.RTA, PvpMode.SIEGE_3V3, PvpMode.WGB, PvpMode.AO),
    synergyIds = setOf("jamire", "bastet", "adriana", "shizuka", "elenoa"),
    summary = "One-shots virtually any unit with Ignore DEF S3 + refreshes allies with Ventilate.", pvpTier = 5
  ),
  Monster(
    id = "jager", name = "Jager", family = "Dragon Knight", element = Element.LIGHT, stars = 5,
    baseSpd = 100, baseHp = 11205, baseAtk = 780, baseDef = 615,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.REFLECT, SkillTag.SUSTAIN, SkillTag.ANTI_CLEAVE),
    leaderSkill = LeaderSkill(LeaderStat.DEF, 50, LeaderScope.ALL),
    recommendedRunes = "Vampire / Will", mainStats = "SPD / CD / HP", turnPriority = 3,
    strongModes = setOf(PvpMode.RTA, PvpMode.SIEGE_3V3, PvpMode.WGB),
    synergyIds = setOf("riley", "ragdoll", "leo", "chandra", "nana"),
    summary = "Immune to CC, stacks massive bonus damage whenever allies are hit, and counters hard.", pvpTier = 5
  ),
  Monster(
    id = "akroma", name = "Akroma", family = "Valkyrja", element = Element.LIGHT, stars = 5,
    baseSpd = 101, baseHp = 11205, baseAtk = 714, baseDef = 703,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = MonsterRole.BRUISER,
    tags = setOf(SkillTag.SILENCE, SkillTag.DMG_REDUCE, SkillTag.ANTI_CLEAVE),
    leaderSkill = LeaderSkill(LeaderStat.HP, 44, LeaderScope.ARENA),
    recommendedRunes = "Violent / Destroy", mainStats = "SPD / CD / HP", turnPriority = 3,
    strongModes = setOf(PvpMode.RTA, PvpMode.AD, PvpMode.SIEGE_3V3, PvpMode.WGB),
    synergyIds = setOf("vanessa", "camilla", "byungchul", "molly", "abellio"),
    counterIds = setOf("nephthys", "rica", "nora", "amber", "cheongpung", "karnal"),
    summary = "Completely immune to ALL debuffs and reduces ally crit chance—ultimate debuff wall.", pvpTier = 4
  ),
  Monster(
    id = "qitian_dasheng", name = "Qitian Dasheng", family = "Monkey King", element = Element.LIGHT, stars = 5,
    baseSpd = 115, baseHp = 11370, baseAtk = 681, baseDef = 681,
    primaryRole = MonsterRole.CONTROL, secondaryRole = null,
    tags = setOf(SkillTag.SLEEP, SkillTag.SLOW, SkillTag.ATB_REDUCE, SkillTag.STUN, SkillTag.STRIP),
    leaderSkill = LeaderSkill(LeaderStat.DEF, 33, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = setOf(PvpMode.RTA, PvpMode.SIEGE_3V3, PvpMode.WGB),
    synergyIds = setOf("moore", "veronica", "lora", "cheongpung", "oliver"),
    summary = "115 base SPD LD5 CC master: 2-turn AoE Sleep + Slow + ATB pushback cycling.", pvpTier = 5
  ),
  Monster(
    id = "geldnir", name = "Geldnir", family = "Lightning Emperor", element = Element.LIGHT, stars = 5,
    baseSpd = 102, baseHp = 11535, baseAtk = 637, baseDef = 714,
    primaryRole = MonsterRole.HEALER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.HEAL, SkillTag.ANTI_CLEAVE, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.RES, 55, LeaderScope.GUILD),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 4,
    strongModes = GUILD_MODES + PvpMode.AD,
    synergyIds = setOf("byungchul", "ophelia", "camilla", "theomars", "nana"),
    summary = "Passively intercepts enemy hits with instant team heals when stacked with Knowledge.", pvpTier = 4
  ),
  Monster(
    id = "seimei", name = "Seimei", family = "Onmyouji", element = Element.LIGHT, stars = 5,
    baseSpd = 103, baseHp = 11535, baseAtk = 681, baseDef = 681,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = MonsterRole.HEALER,
    tags = setOf(SkillTag.CLEANSE, SkillTag.HEAL, SkillTag.DMG_REDUCE, SkillTag.ANTI_CLEAVE, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.DEF, 33, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = ALL_MODES,
    synergyIds = setOf("camilla", "byungchul", "vanessa", "chandra", "nana"),
    counterIds = setOf("nephthys", "rica", "nora", "amber", "bellenus"),
    summary = "Halves incoming debuff durations & heals allies every turn while shutting down debuff teams.", pvpTier = 5
  ),
  Monster(
    id = "shan", name = "Shan", family = "Chimera", element = Element.LIGHT, stars = 5,
    baseSpd = 95, baseHp = 10380, baseAtk = 812, baseDef = 626,
    primaryRole = MonsterRole.BOOSTER, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.STUN, SkillTag.ATB_BOOST, SkillTag.SPD_BUFF, SkillTag.SPD_SCALE),
    leaderSkill = LeaderSkill(LeaderStat.HP, 50, LeaderScope.ALL),
    recommendedRunes = "Swift / Will", mainStats = "SPD / CD / ATK", turnPriority = 1, boostPercent = 25,
    strongModes = ALL_MODES,
    synergyIds = setOf("chiwu", "tiana", "savannah", "leah", "adriana"),
    summary = "AoE guaranteed Stun + 25% team ATB boost + SPD buff + crushing Squall nuke.", pvpTier = 5
  ),
  Monster(
    id = "kovarci", name = "Kovarci", family = "Puppeteer", element = Element.LIGHT, stars = 5,
    baseSpd = 105, baseHp = 11370, baseAtk = 681, baseDef = 670,
    primaryRole = MonsterRole.SUPPORT, secondaryRole = MonsterRole.BOOSTER,
    tags = setOf(SkillTag.IMMUNITY, SkillTag.ATK_BUFF, SkillTag.ATB_BOOST, SkillTag.CLEANSE, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 24, LeaderScope.ARENA),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / HP", turnPriority = 1, boostPercent = 100,
    strongModes = ALL_MODES,
    synergyIds = setOf("sonia", "claire", "masha", "miles", "oliver", "daphnis"),
    summary = "Team Immunity + ATK buff + single-target clean resurge with 24% Arena SPD lead!", pvpTier = 5
  ),
  Monster(
    id = "sylvia", name = "Sylvia", family = "Neostone Agent", element = Element.DARK, stars = 5,
    baseSpd = 104, baseHp = 10875, baseAtk = 681, baseDef = 681,
    primaryRole = MonsterRole.SUPPORT, secondaryRole = MonsterRole.STRIPPER,
    tags = setOf(SkillTag.STRIP, SkillTag.ATB_BOOST, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 33, LeaderScope.GUILD),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / HP", turnPriority = 1,
    strongModes = GUILD_MODES + PvpMode.RTA,
    synergyIds = setOf("byungchul", "theomars", "nana", "feng_yan", "carcano", "perna"),
    summary = "33% Guild SPD lead that passively drags a random ally to attack alongside her every turn.", pvpTier = 5
  ),
  Monster(
    id = "woonsa", name = "Woonsa", family = "Pioneer", element = Element.DARK, stars = 5,
    baseSpd = 118, baseHp = 11700, baseAtk = 681, baseDef = 681,
    primaryRole = MonsterRole.STRIPPER, secondaryRole = MonsterRole.BOOSTER,
    tags = setOf(SkillTag.STRIP, SkillTag.ATB_BOOST, SkillTag.BUFF_BLOCK, SkillTag.HP_SCALE),
    leaderSkill = LeaderSkill(LeaderStat.DEF, 33, LeaderScope.ALL),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / ACC", turnPriority = 1, boostPercent = 15,
    strongModes = ARENA_MODES,
    synergyIds = setOf("psamathe", "oliver", "cheongpung", "savannah", "leah", "kaki"),
    summary = "118 base SPD AoE strip + steal + team ATB boost—one of the fastest turn-1 openers in SW.", pvpTier = 5
  ),
  Monster(
    id = "zeratu", name = "Zeratu", family = "Chimera", element = Element.DARK, stars = 5,
    baseSpd = 95, baseHp = 10710, baseAtk = 823, baseDef = 615,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.STRIPPER,
    tags = setOf(SkillTag.STRIP, SkillTag.IMMUNITY, SkillTag.ATK_BUFF, SkillTag.DOT, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.HP, 50, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / CR / HP", turnPriority = 3,
    strongModes = ALL_MODES,
    synergyIds = setOf("chandra", "riley", "vanessa", "racuni", "sylvia"),
    summary = "Strips on triple-hit crits while permanently maintaining self-ATK buff + Immunity.", pvpTier = 5
  ),
  Monster(
    id = "herteit", name = "Herteit", family = "Lightning Emperor", element = Element.DARK, stars = 5,
    baseSpd = 102, baseHp = 10545, baseAtk = 823, baseDef = 615,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.SNIPER,
    tags = setOf(SkillTag.STRIP, SkillTag.ATK_BUFF, SkillTag.DEF_BUFF, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.ATK, 38, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / CD / HP", turnPriority = 3,
    strongModes = GUILD_MODES + PvpMode.RTA,
    synergyIds = setOf("aaliyah", "woosa", "riley", "bolverk"),
    summary = "Absorbs enemy ATK & DEF permanently while firing devastating S3 Endless Desire bursts.", pvpTier = 5
  ),
  Monster(
    id = "han", name = "Han", family = "Ninja", element = Element.DARK, stars = 5,
    baseSpd = 107, baseHp = 10545, baseAtk = 845, baseDef = 582,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.ATB_BOOST, SkillTag.STUN, SkillTag.ATB_REDUCE),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 30, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / CD / ATK", turnPriority = 2,
    strongModes = ALL_MODES,
    synergyIds = setOf("rob_dark", "giana", "nephthys", "maximilian", "sylvia", "veronica"),
    summary = "30% Dark SPD lead with rapid ATB-cycling stun/nuke turns that delete carries effortlessly.", pvpTier = 5
  ),
  Monster(
    id = "vivachel", name = "Vivachel", family = "Harp Magician", element = Element.DARK, stars = 5,
    baseSpd = 102, baseHp = 11370, baseAtk = 615, baseDef = 670,
    primaryRole = MonsterRole.SUPPORT, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.SLEEP, SkillTag.IMMUNITY, SkillTag.CLEANSE, SkillTag.IGNORE_DEF, SkillTag.HEAL),
    leaderSkill = LeaderSkill(LeaderStat.HP, 33, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = ALL_MODES,
    synergyIds = setOf("leo", "ragdoll", "mo_long", "byungchul", "nana"),
    summary = "Swaps target's HP% & ATB%—instant combo with Leo/Mo Long to execute any tank.", pvpTier = 5
  ),
  Monster(
    id = "trinity", name = "Trinity", family = "Valkyrja", element = Element.DARK, stars = 5,
    baseSpd = 101, baseHp = 10710, baseAtk = 780, baseDef = 626,
    primaryRole = MonsterRole.CLEAVE_DD, secondaryRole = null,
    tags = setOf(SkillTag.IGNORE_DEF, SkillTag.INVINCIBLE),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 33, LeaderScope.ARENA),
    recommendedRunes = "Rage / Will", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = ARENA_MODES,
    synergyIds = setOf("tiana", "galleon", "chiwu", "leah", "kaki", "kabilla"),
    summary = "33% Arena SPD lead Ragnarok cleave nuker that deals flat 15% max-HP damage + strong AoE burst.", pvpTier = 4
  ),
  Monster(
    id = "nyx", name = "Nyx", family = "Fairy King", element = Element.DARK, stars = 5,
    baseSpd = 98, baseHp = 10710, baseAtk = 747, baseDef = 659,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.STRIP, SkillTag.RESET, SkillTag.DMG_REDUCE, SkillTag.ANTI_CLEAVE),
    leaderSkill = LeaderSkill(LeaderStat.RES, 55, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = ALL_MODES,
    synergyIds = setOf("psamathe", "rica", "nora", "camilla", "byungchul", "vanessa"),
    summary = "Boosts team RES, extends enemy debuffs by 1 turn, and adds innate 30% chance to resist debuffs.", pvpTier = 4
  ),
  Monster(
    id = "mi_ying", name = "Mi Ying", family = "Panda Warrior", element = Element.DARK, stars = 5,
    baseSpd = 96, baseHp = 11370, baseAtk = 790, baseDef = 637,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.DEF_BREAK,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.CLEANSE, SkillTag.HEAL, SkillTag.REFLECT, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.ATK, 38, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / ATK / HP", turnPriority = 3,
    strongModes = ALL_MODES,
    synergyIds = setOf("aaliyah", "riley", "chandra", "vanessa", "sylvia"),
    summary = "Self-buffing Counter/Heal dark panda that reduces damage taken from lower-ATK targets by 50%.", pvpTier = 5
  ),
  Monster(
    id = "talisha", name = "Beelzebub", family = "Demon", element = Element.DARK, stars = 5,
    baseSpd = 97, baseHp = 9885, baseAtk = 878, baseDef = 593,
    primaryRole = MonsterRole.REVIVER, secondaryRole = MonsterRole.SNIPER,
    tags = setOf(SkillTag.REVIVE, SkillTag.IGNORE_DEF, SkillTag.ANTI_CLEAVE, SkillTag.THREAT),
    leaderSkill = LeaderSkill(LeaderStat.ATK, 38, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "ATK / CD / ATK", turnPriority = 4,
    strongModes = setOf(PvpMode.RTA, PvpMode.SIEGE_3V3, PvpMode.WGB, PvpMode.AD),
    synergyIds = setOf("nana", "vanessa", "triana", "byungchul", "camilla"),
    summary = "If defeated, steals 100% ATB and revives automatically once ANY ally or enemy falls!", pvpTier = 5
  ),
  Monster(
    id = "velaska", name = "Velaska", family = "Specter Princess", element = Element.DARK, stars = 5,
    baseSpd = 103, baseHp = 11040, baseAtk = 769, baseDef = 648,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.STRIP, SkillTag.DEF_BREAK, SkillTag.ATB_BOOST, SkillTag.SUSTAIN, SkillTag.ANTI_CLEAVE),
    leaderSkill = LeaderSkill(LeaderStat.HP, 33, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 3,
    strongModes = ALL_MODES,
    synergyIds = setOf("byungchul", "camilla", "oliver", "vanessa", "nana"),
    summary = "Punishes kills with explosive tempo gain and relentless debuff/damage loops.", pvpTier = 5
  )
)
