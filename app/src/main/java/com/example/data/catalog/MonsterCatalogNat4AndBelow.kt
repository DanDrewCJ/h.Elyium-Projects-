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

internal val NAT4_AND_BELOW_MONSTERS: List<Monster> = listOf(
  // ==================== FIRE NAT 4 / 3 / 2A ====================
  Monster(
    id = "clara", name = "Clara", family = "Pierret", element = Element.FIRE, stars = 4,
    baseSpd = 103, baseHp = 9720, baseAtk = 769, baseDef = 571,
    primaryRole = MonsterRole.STRIPPER, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.STRIP, SkillTag.STUN),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / ACC", turnPriority = 1,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3, PvpMode.WGB, PvpMode.AD),
    synergyIds = setOf("savannah", "carcano", "vigor_2a", "yen", "theomars", "miho_2a", "kaki"),
    summary = "Multi-hit AoE strip + stun machine when at full HP—legendary Siege 4★ & AD opener.", pvpTier = 5
  ),
  Monster(
    id = "kaki", name = "Kaki", family = "Onimusha", element = Element.FIRE, stars = 4,
    baseSpd = 97, baseHp = 9885, baseAtk = 823, baseDef = 615,
    primaryRole = MonsterRole.CLEAVE_DD, secondaryRole = MonsterRole.BRUISER,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.DEF_SCALE, SkillTag.ANTI_CLEAVE),
    recommendedRunes = "Violent / Will", mainStats = "SPD / ATK / ATK", turnPriority = 3,
    strongModes = ALL_MODES + PvpMode.SIEGE_4STAR,
    synergyIds = setOf("tiana", "galleon", "chiwu", "bastet", "adriana", "poseidon", "clara"),
    counterIds = setOf("camilla", "ragdoll", "artamiel", "miho_2a", "kinki", "molly"),
    summary = "Cannot crit (dodges Camilla/Ragdoll/Artamiel/Miho) while hitting like a truck with DEF scaling.", pvpTier = 5
  ),
  Monster(
    id = "carcano", name = "Carcano", family = "Sniper Mk.I", element = Element.FIRE, stars = 4,
    baseSpd = 98, baseHp = 9390, baseAtk = 780, baseDef = 582,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.DEF_BREAK,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.THREAT, SkillTag.IGNORE_DEF),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 24, LeaderScope.GUILD),
    recommendedRunes = "Violent / Will", mainStats = "SPD / CD / HP", turnPriority = 3,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("triana", "chilling", "vigor_2a", "eshir_2a", "clara", "molly", "iris"),
    summary = "24% Guild SPD lead that passively applies DEF break and fires crushing Hidden Aim snipes.", pvpTier = 5
  ),
  Monster(
    id = "racuni", name = "Racuni", family = "Harg", element = Element.FIRE, stars = 3,
    baseSpd = 105, baseHp = 9390, baseAtk = 461, baseDef = 648,
    primaryRole = MonsterRole.SUPPORT, secondaryRole = MonsterRole.HEALER,
    tags = setOf(SkillTag.CLEANSE, SkillTag.HEAL, SkillTag.ATB_BOOST, SkillTag.SPD_BUFF, SkillTag.SUSTAIN),
    recommendedRunes = "Violent / Endure", mainStats = "SPD / HP / HP", turnPriority = 2, boostPercent = 100,
    strongModes = ALL_MODES + PvpMode.SIEGE_4STAR,
    synergyIds = setOf("miles", "oliver", "masha", "laika", "byungchul", "karnal", "tesarion", "tractor", "windy"),
    counterIds = setOf("rica", "karnal", "nora", "sagar", "cheongpung"),
    summary = "F2P Nat 3 superstar: passively cleanses 2 debuffs + heals lowest ally and resurges your carry.", pvpTier = 5
  ),
  Monster(
    id = "khmun", name = "Khmun", family = "Anubis", element = Element.FIRE, stars = 4,
    baseSpd = 98, baseHp = 10875, baseAtk = 593, baseDef = 626,
    primaryRole = MonsterRole.SUPPORT, secondaryRole = MonsterRole.BRUISER,
    tags = setOf(SkillTag.SHIELD, SkillTag.HEAL_BLOCK, SkillTag.DESTROY, SkillTag.HP_SCALE, SkillTag.SUSTAIN),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 24, LeaderScope.GUILD),
    recommendedRunes = "Destroy / Will", mainStats = "SPD / HP / HP", turnPriority = 3,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("vigor_2a", "skogel", "carcano", "triana", "tesarion", "iris", "molly"),
    summary = "24% Guild SPD lead granting a thick HP shield every turn to the lowest-HP ally.", pvpTier = 4
  ),
  Monster(
    id = "harmonia", name = "Harmonia", family = "Harp Magician", element = Element.FIRE, stars = 4, isF2p = true,
    baseSpd = 103, baseHp = 10545, baseAtk = 593, baseDef = 637,
    primaryRole = MonsterRole.HEALER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.CLEANSE, SkillTag.IMMUNITY, SkillTag.HEAL, SkillTag.SLEEP, SkillTag.SUSTAIN, SkillTag.IGNORE_DEF),
    recommendedRunes = "Violent / Nemesis", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = SIEGE_ALL + PvpMode.RTA,
    synergyIds = setOf("mo_long", "rakan", "taranys", "vigor_2a", "jeanne", "skogel"),
    summary = "Fusion MVP: balances HP between lowest ally and highest enemy to nuke tanks while granting Immunity.", pvpTier = 4
  ),
  Monster(
    id = "verdehile", name = "Verdehile", family = "Vampire", element = Element.FIRE, stars = 4, isF2p = true,
    baseSpd = 99, baseHp = 9885, baseAtk = 812, baseDef = 505,
    primaryRole = MonsterRole.BOOSTER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.ATB_BOOST, SkillTag.PASSIVE_CUT, SkillTag.ANTI_CLEAVE),
    recommendedRunes = "Violent / Revenge", mainStats = "SPD / CR / HP", turnPriority = 4, boostPercent = 20,
    strongModes = setOf(PvpMode.RTA, PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3),
    synergyIds = setOf("leo", "ragdoll", "riley", "abellio", "diana", "helena"),
    counterIds = setOf("cheongpung", "savannah", "moore", "ethna"),
    summary = "Boosts entire team ATB 40% every turn on crits; triple-revenge build punishes AoE cleaves.", pvpTier = 5
  ),
  Monster(
    id = "chloe", name = "Chloe", family = "Epikion Priest", element = Element.FIRE, stars = 4,
    baseSpd = 111, baseHp = 11700, baseAtk = 549, baseDef = 648,
    primaryRole = MonsterRole.SUPPORT, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.IMMUNITY, SkillTag.INVINCIBLE, SkillTag.HEAL),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / HP", turnPriority = 1,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3, PvpMode.AO),
    synergyIds = setOf("lushen", "kaki", "galleon", "sonia", "katarina"),
    summary = "111 base SPD team Invincibility + 2-turn Immunity—safe answer to non-stripper defenses.", pvpTier = 4
  ),
  Monster(
    id = "antares", name = "Antares", family = "Lich", element = Element.FIRE, stars = 4,
    baseSpd = 96, baseHp = 10215, baseAtk = 714, baseDef = 615,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.STUN, SkillTag.SLOW, SkillTag.PASSIVE_CUT, SkillTag.ANTI_CLEAVE),
    recommendedRunes = "Despair / Will", mainStats = "HP / CD / ATK", turnPriority = 4,
    strongModes = setOf(PvpMode.RTA, PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3),
    synergyIds = setOf("riley", "leo", "abellio", "juno", "camilla"),
    counterIds = setOf("cheongpung", "oliver", "giana", "moore", "rob_dark", "ethna", "seara"),
    summary = "Interrupts turn-cycling teams with random free turns + AoE despair stuns.", pvpTier = 4
  ),
  Monster(
    id = "sath", name = "Sath (2A)", family = "Grim Reaper", element = Element.FIRE, stars = 3, isSecondAwakened = true, isF2p = true,
    baseSpd = 106, baseHp = 10380, baseAtk = 725, baseDef = 549,
    primaryRole = MonsterRole.CONTROL, secondaryRole = MonsterRole.CLEAVE_DD,
    tags = setOf(SkillTag.DOT, SkillTag.HEAL_BLOCK),
    recommendedRunes = "Will / Shield", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_4STAR),
    synergyIds = setOf("nora", "rica", "amber", "tatu", "haegang", "thrain_2a"),
    summary = "Doubles ALL DOT damage passively and applies heal block—anchor of DOT offense teams.", pvpTier = 4
  ),
  Monster(
    id = "draco", name = "Draco", family = "Brownie Magician", element = Element.FIRE, stars = 4,
    baseSpd = 106, baseHp = 10050, baseAtk = 593, baseDef = 659,
    primaryRole = MonsterRole.BOOSTER, secondaryRole = MonsterRole.DEF_BREAK,
    tags = setOf(SkillTag.ATB_BOOST, SkillTag.IMMUNITY, SkillTag.DEF_BREAK),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / HP", turnPriority = 1, boostPercent = 30,
    strongModes = setOf(PvpMode.RTA, PvpMode.SIEGE_4STAR, PvpMode.AO),
    synergyIds = setOf("lushen", "kaki", "garo", "bastet", "leah"),
    summary = "106 base SPD 30% ATB boost + Immunity + S2 AoE DEF break for fast 4★ cleaves.", pvpTier = 4
  ),
  Monster(
    id = "raoq_2a", name = "Raoq (2A)", family = "Inugami", element = Element.FIRE, stars = 3, isSecondAwakened = true, isF2p = true,
    baseSpd = 108, baseHp = 9720, baseAtk = 736, baseDef = 615,
    primaryRole = MonsterRole.DEF_BREAK, secondaryRole = MonsterRole.SNIPER,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.THREAT),
    recommendedRunes = "Violent / Will", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("verd", "verdehile", "carcano", "khmun", "vigor_2a"),
    summary = "High-tempo 2A attacker with S1 DEF break, multi-scratch procs, and Team Up cooldown reduction.", pvpTier = 4
  ),

  // ==================== WATER NAT 4 / 3 / 2A ====================
  Monster(
    id = "galleon", name = "Galleon", family = "Pirate Captain", element = Element.WATER, stars = 4,
    baseSpd = 108, baseHp = 10215, baseAtk = 714, baseDef = 549,
    primaryRole = MonsterRole.DEF_BREAK, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.ATK_BUFF, SkillTag.ATB_REDUCE),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 24, LeaderScope.GUILD),
    recommendedRunes = "Shield / Will", mainStats = "SPD / HP / ACC", turnPriority = 2,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3, PvpMode.WGB),
    synergyIds = setOf("tiana", "chiwu", "zaiross", "poseidon", "kaki", "alicia", "clara", "pungbaek", "leah", "julie"),
    summary = "Time to Loot! Simultaneous AoE DEF break + ATK buff + 24% Guild SPD lead—cleave legend.", pvpTier = 5
  ),
  Monster(
    id = "vigor_2a", name = "Vigor (2A)", family = "Werewolf", element = Element.WATER, stars = 3, isSecondAwakened = true, isF2p = true,
    baseSpd = 115, baseHp = 11700, baseAtk = 593, baseDef = 637,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.SPD_BUFF, SkillTag.HEAL, SkillTag.HEAL_BLOCK, SkillTag.HP_SCALE, SkillTag.ANTI_CLEAVE),
    recommendedRunes = "Violent / Destroy", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = ALL_MODES + PvpMode.SIEGE_4STAR,
    synergyIds = setOf("clara", "khmun", "carcano", "triana", "skogel", "molly", "iris", "harmonia"),
    summary = "115 base SPD beast: anti-crit heal + SPD buff + Shred DEF break + heal block.", pvpTier = 5
  ),
  Monster(
    id = "lulu_2a", name = "Lulu (2A)", family = "Howl", element = Element.WATER, stars = 2, isSecondAwakened = true, isF2p = true,
    baseSpd = 100, baseHp = 10875, baseAtk = 461, baseDef = 637,
    primaryRole = MonsterRole.HEALER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.CLEANSE, SkillTag.IMMUNITY, SkillTag.HEAL, SkillTag.SUSTAIN),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = ALL_MODES + PvpMode.SIEGE_4STAR,
    synergyIds = setOf("tractor", "windy", "laika", "tesarion", "mo_long", "feng_yan", "bolverk"),
    summary = "Cheap F2P Nat 2 (2A) cleansing/immunity healing powerhouse—wins Siege offenses effortlessly.", pvpTier = 5
  ),
  Monster(
    id = "tractor", name = "Tractor", family = "Frankenstein", element = Element.WATER, stars = 3, isF2p = true,
    baseSpd = 98, baseHp = 10050, baseAtk = 428, baseDef = 692,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.DEF_SCALE, SkillTag.STUN, SkillTag.PROVOKE, SkillTag.SUSTAIN, SkillTag.ANTI_CLEAVE),
    recommendedRunes = "Destroy / Revenge", mainStats = "DEF / CD / DEF", turnPriority = 4,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("windy", "lulu_2a", "racuni", "riley", "aaliyah"),
    counterIds = setOf("clara", "savannah", "carcano", "galleon", "kaki", "vigor_2a"),
    summary = "Passive immune to DEF break + ATB gain on hits; iconic Siege offense staple with Windy + Lulu.", pvpTier = 5
  ),
  Monster(
    id = "chilling", name = "Chilling", family = "Jack-o'-lantern", element = Element.WATER, stars = 4,
    baseSpd = 101, baseHp = 10215, baseAtk = 681, baseDef = 593,
    primaryRole = MonsterRole.STRIPPER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.STRIP, SkillTag.SPD_BUFF, SkillTag.CRIT_BUFF, SkillTag.SLOW, SkillTag.SPD_SCALE),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = SIEGE_ALL + PvpMode.RTA,
    synergyIds = setOf("carcano", "vigor_2a", "triana", "miles", "theomars"),
    counterIds = setOf("woosa", "chloe", "khmun", "riley", "rakan", "tractor", "windy"),
    summary = "Steals buffs on every S1 hit while boosting team SPD + CR—premier buff-team counter.", pvpTier = 4
  ),
  Monster(
    id = "orion", name = "Orion", family = "Brownie Magician", element = Element.WATER, stars = 4,
    baseSpd = 106, baseHp = 10215, baseAtk = 582, baseDef = 659,
    primaryRole = MonsterRole.BOOSTER, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.ATB_BOOST, SkillTag.STRIP, SkillTag.DEF_BREAK, SkillTag.STUN, SkillTag.HEAL_BLOCK),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / HP", turnPriority = 1, boostPercent = 30,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3, PvpMode.WGB, PvpMode.AD),
    synergyIds = setOf("seara", "khmun", "miho_2a", "garo", "susano", "carcano"),
    summary = "Chaotic RNG 30% ATB booster that strips, stuns, DEF breaks, and heal blocks in one prank.", pvpTier = 4
  ),
  Monster(
    id = "julie", name = "Julie", family = "Pierret", element = Element.WATER, stars = 4,
    baseSpd = 103, baseHp = 9720, baseAtk = 834, baseDef = 549,
    primaryRole = MonsterRole.CLEAVE_DD, secondaryRole = null,
    tags = setOf(SkillTag.STRIP),
    recommendedRunes = "Rage / Blade", mainStats = "ATK / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_4STAR),
    synergyIds = setOf("tiana", "galleon", "lushen", "adriana", "bastet", "clara"),
    counterIds = setOf("miho_2a", "kinki", "laika", "garo", "triana"),
    summary = "6-hit AoE nuke at full HP—softens Fire defenses & strips Nemesis cuts for Lushen follow-up.", pvpTier = 4
  ),
  Monster(
    id = "rina", name = "Rina", family = "Epikion Priest", element = Element.WATER, stars = 3, isF2p = true,
    baseSpd = 96, baseHp = 10875, baseAtk = 461, baseDef = 637,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = MonsterRole.HEALER,
    tags = setOf(SkillTag.SHIELD, SkillTag.HEAL, SkillTag.ANTI_CLEAVE, SkillTag.SUSTAIN),
    recommendedRunes = "Destroy / Energy", mainStats = "HP / HP / HP", turnPriority = 4,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3, PvpMode.AD),
    synergyIds = setOf("belial", "camilla", "tractor", "windy"),
    summary = "Infinite self-shield when hit by critical strikes—soaks Wind nukers effortlessly in Siege.", pvpTier = 3
  ),
  Monster(
    id = "megan", name = "Megan", family = "Mystic Witch", element = Element.WATER, stars = 3, isF2p = true,
    baseSpd = 97, baseHp = 9555, baseAtk = 582, baseDef = 571,
    primaryRole = MonsterRole.BOOSTER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.ATB_BOOST, SkillTag.ATK_BUFF, SkillTag.DEF_BUFF, SkillTag.STRIP, SkillTag.BUFF_BLOCK),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / HP", turnPriority = 1, boostPercent = 20,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_4STAR),
    synergyIds = setOf("lushen", "leo", "bernard", "kaki", "julie"),
    summary = "Budget Bastet with 20% ATB boost, ATK+DEF buff, and S2 single-target strip/block buffs.", pvpTier = 3
  ),
  Monster(
    id = "tyron", name = "Tyron", family = "Sylph", element = Element.WATER, stars = 4,
    baseSpd = 105, baseHp = 10215, baseAtk = 725, baseDef = 604,
    primaryRole = MonsterRole.CONTROL, secondaryRole = null,
    tags = setOf(SkillTag.FREEZE, SkillTag.ATB_REDUCE, SkillTag.SLOW, SkillTag.GLANCING),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 19, LeaderScope.ALL),
    recommendedRunes = "Despair / Will", mainStats = "SPD / HP / ACC", turnPriority = 2,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.AO),
    synergyIds = setOf("tiana", "clara", "galleon", "rica", "amber"),
    summary = "19% universal SPD lead with AoE Freeze, Slow, Glancing, and 100% ATB pushback.", pvpTier = 4
  ),
  Monster(
    id = "suiki", name = "Suiki", family = "Onimusha", element = Element.WATER, stars = 4,
    baseSpd = 97, baseHp = 10380, baseAtk = 801, baseDef = 593,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.CLEAVE_DD,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.DESTROY, SkillTag.ANTI_CLEAVE, SkillTag.SUSTAIN),
    recommendedRunes = "Violent / Destroy", mainStats = "SPD / ATK / HP", turnPriority = 3,
    strongModes = SIEGE_ALL + PvpMode.RTA,
    synergyIds = setOf("riley", "aaliyah", "lulu_2a", "chandra", "vigor_2a"),
    counterIds = setOf("camilla", "ragdoll", "miho_2a", "kinki", "artamiel"),
    summary = "Cannot crit + stacks massive bonus ATK over long fights—destroys stall comps.", pvpTier = 4
  ),
  Monster(
    id = "kona", name = "Konamiya", family = "Garuda", element = Element.WATER, stars = 2, isF2p = true,
    baseSpd = 91, baseHp = 9555, baseAtk = 428, baseDef = 483,
    primaryRole = MonsterRole.BOOSTER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.CLEANSE, SkillTag.HEAL, SkillTag.ATK_BUFF, SkillTag.ATB_BOOST),
    recommendedRunes = "Fight / Fight / Will", mainStats = "SPD / HP / HP", turnPriority = 2, boostPercent = 100,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_4STAR),
    synergyIds = setOf("lushen", "dova", "leo", "covenant"),
    summary = "100% ATB Resurge + ATK buff + full cleanse on a cheap Nat 2—best fat-Lushen enabler.", pvpTier = 4
  ),

  // ==================== WIND NAT 4 / 3 / 2A ====================
  Monster(
    id = "lushen", name = "Lushen", family = "Joker", element = Element.WIND, stars = 4,
    baseSpd = 103, baseHp = 9225, baseAtk = 900, baseDef = 461,
    primaryRole = MonsterRole.CLEAVE_DD, secondaryRole = null,
    tags = setOf(SkillTag.IGNORE_DEF, SkillTag.HEAL_BLOCK),
    recommendedRunes = "Rage / Blade", mainStats = "ATK / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3, PvpMode.RTA),
    synergyIds = setOf("bastet", "adriana", "bernard", "kabilla", "teon", "kona", "leo", "lucifer", "megan", "julie"),
    counterIds = setOf("camilla", "byungchul", "feng_yan", "woosa", "aaliyah", "riley", "bolverk"),
    summary = "The legendary AoE Ignore DEF nuker—needs zero stripper or DEF break, just ATK buff!", pvpTier = 5
  ),
  Monster(
    id = "triana", name = "Triana", family = "Harp Magician", element = Element.WIND, stars = 4,
    baseSpd = 102, baseHp = 10875, baseAtk = 582, baseDef = 637,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = MonsterRole.HEALER,
    tags = setOf(SkillTag.CLEANSE, SkillTag.IMMUNITY, SkillTag.HEAL, SkillTag.SLEEP, SkillTag.PASSIVE_CUT, SkillTag.ANTI_CLEAVE),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 4,
    strongModes = ALL_MODES + PvpMode.SIEGE_4STAR,
    synergyIds = setOf("vanessa", "carcano", "vigor_2a", "miho_2a", "byungchul", "camilla", "molly"),
    summary = "Prevents lethal hit on an ally passively and immediately cuts in with turn + heal/immunity.", pvpTier = 5
  ),
  Monster(
    id = "windy", name = "Windy", family = "Jack-o'-lantern", element = Element.WIND, stars = 4,
    baseSpd = 101, baseHp = 10545, baseAtk = 637, baseDef = 615,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = MonsterRole.BRUISER,
    tags = setOf(SkillTag.SHIELD, SkillTag.SPD_BUFF, SkillTag.CRIT_BUFF, SkillTag.SLOW, SkillTag.ANTI_CLEAVE, SkillTag.SUSTAIN),
    recommendedRunes = "Destroy / Revenge", mainStats = "HP / HP / HP", turnPriority = 4,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("tractor", "lulu_2a", "racuni", "riley"),
    counterIds = setOf("carcano", "clara", "vigor_2a", "kaki", "savannah", "chilling"),
    summary = "Gains a fresh shield every time he is attacked—unkillable tank alongside Tractor & Lulu.", pvpTier = 5
  ),
  Monster(
    id = "bernard", name = "Bernard (2A)", family = "Griffon", element = Element.WIND, stars = 3, isSecondAwakened = true, isF2p = true,
    baseSpd = 111, baseHp = 11205, baseAtk = 494, baseDef = 714,
    primaryRole = MonsterRole.BOOSTER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.ATB_BOOST, SkillTag.SPD_BUFF, SkillTag.DEF_BREAK),
    recommendedRunes = "Swift / Broken", mainStats = "SPD / HP / HP", turnPriority = 1, boostPercent = 30,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3),
    synergyIds = setOf("lushen", "megan", "bastet", "adriana", "kaki", "julie"),
    summary = "Accessible 111 base SPD 30% ATB booster with SPD buff for fast turn-1 cleaves.", pvpTier = 4
  ),
  Monster(
    id = "skogel", name = "Skogul", family = "Giant Warrior", element = Element.WIND, stars = 4,
    baseSpd = 95, baseHp = 11205, baseAtk = 549, baseDef = 615,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.IGNORE_DEF, SkillTag.HP_SCALE, SkillTag.SUSTAIN),
    recommendedRunes = "Vampire / Will", mainStats = "HP / HP / HP", turnPriority = 3,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("vigor_2a", "khmun", "harmonia", "triana", "lulu_2a", "riley"),
    summary = "Throws an Atlas Stone dealing guaranteed max-HP AoE true damage divided among enemies.", pvpTier = 4
  ),
  Monster(
    id = "fuuki", name = "Fuuki", family = "Onimusha", element = Element.WIND, stars = 4,
    baseSpd = 97, baseHp = 10875, baseAtk = 714, baseDef = 615,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.HP_SCALE, SkillTag.SUSTAIN, SkillTag.ANTI_CLEAVE),
    recommendedRunes = "Violent / Destroy", mainStats = "SPD / HP / HP", turnPriority = 3,
    strongModes = SIEGE_ALL + PvpMode.RTA,
    synergyIds = setOf("riley", "aaliyah", "racuni", "lulu_2a", "byungchul"),
    counterIds = setOf("camilla", "ragdoll", "miho_2a", "kinki", "molly"),
    summary = "Cannot crit + gains bonus damage & healing based on missing HP—slippery Wind bruiser.", pvpTier = 4
  ),
  Monster(
    id = "delphoi", name = "Delphoi", family = "Undine", element = Element.WIND, stars = 4,
    baseSpd = 96, baseHp = 11040, baseAtk = 549, baseDef = 670,
    primaryRole = MonsterRole.SUPPORT, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.CLEANSE, SkillTag.IMMUNITY, SkillTag.HEAL, SkillTag.RESET, SkillTag.SLOW),
    leaderSkill = LeaderSkill(LeaderStat.DEF, 40, LeaderScope.ALL),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / DEF", turnPriority = 2,
    strongModes = SIEGE_ALL + PvpMode.AO,
    synergyIds = setOf("feng_yan", "leo", "bolverk", "copper", "bulldozer"),
    summary = "Cleanse + 2-turn Immunity + heal + single-target cooldown reset.", pvpTier = 4
  ),
  Monster(
    id = "copper", name = "Copper", family = "Living Armor", element = Element.WIND, stars = 3, isF2p = true,
    baseSpd = 98, baseHp = 7905, baseAtk = 505, baseDef = 692,
    primaryRole = MonsterRole.SNIPER, secondaryRole = null,
    tags = setOf(SkillTag.IGNORE_DEF, SkillTag.DEF_SCALE, SkillTag.STUN),
    recommendedRunes = "Rage / Blade", mainStats = "DEF / CD / DEF", turnPriority = 3,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("imesety", "delphoi", "bulldozer", "randy", "olivia"),
    summary = "Classic Guild sniper: deletes low-DEF water/wind/LD targets with DEF-scaling Ignore DEF.", pvpTier = 4
  ),
  Monster(
    id = "imesety", name = "Imesety", family = "Horus", element = Element.WIND, stars = 4,
    baseSpd = 102, baseHp = 9720, baseAtk = 604, baseDef = 648,
    primaryRole = MonsterRole.BOOSTER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.DEF_BUFF, SkillTag.CRIT_BUFF, SkillTag.ATB_BOOST, SkillTag.ATB_REDUCE, SkillTag.SLOW),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / HP", turnPriority = 1, boostPercent = 100,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("copper", "bulldozer", "feng_yan", "tractor", "verad"),
    summary = "Enables Copper/Bulldozer one-shots with team DEF+CR buff and 100% ATB push.", pvpTier = 4
  ),
  Monster(
    id = "cichlid", name = "Cichlid", family = "Mermaid", element = Element.WIND, stars = 4,
    baseSpd = 95, baseHp = 10545, baseAtk = 582, baseDef = 659,
    primaryRole = MonsterRole.SUPPORT, secondaryRole = MonsterRole.STRIPPER,
    tags = setOf(SkillTag.STRIP, SkillTag.DEF_BREAK, SkillTag.RESET, SkillTag.CLEANSE, SkillTag.SHIELD, SkillTag.IMMUNITY),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("tractor", "windy", "carcano", "byungchul", "skogel"),
    summary = "Swiss-army knife: S3 strips, DEF breaks, and resets CDs; S2 cleanses, shields, and grants Immunity.", pvpTier = 4
  ),
  Monster(
    id = "rob_wind", name = "Gina / Robos", family = "ROBO-P27", element = Element.WIND, stars = 4,
    baseSpd = 106, baseHp = 10380, baseAtk = 659, baseDef = 615,
    primaryRole = MonsterRole.CONTROL, secondaryRole = MonsterRole.STRIPPER,
    tags = setOf(SkillTag.STRIP, SkillTag.ATB_REDUCE, SkillTag.STUN),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / ACC", turnPriority = 1,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.RTA),
    synergyIds = setOf("cheongpung", "haegang", "oliver", "savannah"),
    summary = "Fast AoE strip + ATB disruptor with self-destruct nuke pressure.", pvpTier = 3
  ),

  // ==================== LIGHT NAT 4 / 3 / 2A ====================
  Monster(
    id = "kinki", name = "Kinki", family = "Onimusha", element = Element.LIGHT, stars = 4,
    baseSpd = 97, baseHp = 10875, baseAtk = 714, baseDef = 626,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = MonsterRole.BRUISER,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.REFLECT, SkillTag.DMG_REDUCE, SkillTag.ANTI_CLEAVE, SkillTag.SUSTAIN),
    recommendedRunes = "Violent / Destroy", mainStats = "SPD / ATK / HP", turnPriority = 3,
    strongModes = ALL_MODES + PvpMode.SIEGE_4STAR,
    synergyIds = setOf("molly", "triana", "byungchul", "camilla", "iris", "vigor_2a"),
    counterIds = setOf("lushen", "psamathe", "savannah", "sonia", "clara"),
    summary = "Immune to critical hits, takes reduced dmg, and counters with DEF-breaking swings.", pvpTier = 5
  ),
  Monster(
    id = "molly", name = "Molly", family = "Mermaid", element = Element.LIGHT, stars = 4,
    baseSpd = 95, baseHp = 10710, baseAtk = 593, baseDef = 659,
    primaryRole = MonsterRole.HEALER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.HEAL, SkillTag.CLEANSE, SkillTag.SHIELD, SkillTag.GLANCING, SkillTag.ANTI_CLEAVE, SkillTag.SUSTAIN),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 4,
    strongModes = ALL_MODES + PvpMode.SIEGE_4STAR,
    synergyIds = setOf("kinki", "carcano", "vigor_2a", "byungchul", "camilla", "triana", "artamiel"),
    summary = "Passive 15% glancing shield + 10% heal every turn makes teammates frustratingly hard to kill.", pvpTier = 5
  ),
  Monster(
    id = "eshir_2a", name = "Eshir (2A)", family = "Werewolf", element = Element.LIGHT, stars = 3, isSecondAwakened = true, isF2p = true,
    baseSpd = 115, baseHp = 11370, baseAtk = 571, baseDef = 615,
    primaryRole = MonsterRole.BOOSTER, secondaryRole = MonsterRole.STRIPPER,
    tags = setOf(SkillTag.ATB_BOOST, SkillTag.SPD_BUFF, SkillTag.STRIP, SkillTag.HEAL, SkillTag.HEAL_BLOCK, SkillTag.HP_SCALE),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / HP", turnPriority = 1, boostPercent = 15,
    strongModes = ALL_MODES + PvpMode.SIEGE_4STAR,
    synergyIds = setOf("lushen", "sonia", "claire", "savannah", "carcano", "adriana", "kaki"),
    summary = "115 base SPD booster + SPD buff + heal + multi-hit strip S3—S-tier F2P Siege & RTA contest unit.", pvpTier = 5
  ),
  Monster(
    id = "fran", name = "Fran", family = "Fairy Queen", element = Element.LIGHT, stars = 3, isF2p = true,
    baseSpd = 103, baseHp = 10215, baseAtk = 681, baseDef = 505,
    primaryRole = MonsterRole.HEALER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.IMMUNITY, SkillTag.ATK_BUFF, SkillTag.CLEANSE, SkillTag.HEAL, SkillTag.ATB_REDUCE, SkillTag.SUSTAIN),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = SIEGE_ALL + PvpMode.RTA,
    synergyIds = setOf("loren", "verd", "verdehile", "tesarion", "raoq_2a", "lushen", "kaki"),
    summary = "Beloved F2P queen: 2-turn Immunity + ATK buff + heal + single-target cleanse + ATB pushback.", pvpTier = 4
  ),
  Monster(
    id = "loren", name = "Loren", family = "Cow Girl", element = Element.LIGHT, stars = 3, isF2p = true,
    baseSpd = 102, baseHp = 9225, baseAtk = 681, baseDef = 527,
    primaryRole = MonsterRole.CONTROL, secondaryRole = MonsterRole.DEF_BREAK,
    tags = setOf(SkillTag.STRIP, SkillTag.DEF_BREAK, SkillTag.ATB_REDUCE, SkillTag.SLOW, SkillTag.HEAL_BLOCK),
    recommendedRunes = "Swift / Will", mainStats = "SPD / HP / ACC", turnPriority = 2,
    strongModes = SIEGE_ALL + PvpMode.RTA,
    synergyIds = setOf("fran", "verdehile", "raoq_2a", "carcano", "vigor_2a"),
    summary = "F2P Secret Dungeon hero: strips, DEF breaks, slows, and pushes back ATB on every attack.", pvpTier = 4
  ),
  Monster(
    id = "leah", name = "Leah", family = "Blade Dancer", element = Element.LIGHT, stars = 4,
    baseSpd = 104, baseHp = 9390, baseAtk = 845, baseDef = 560,
    primaryRole = MonsterRole.CLEAVE_DD, secondaryRole = null,
    tags = setOf(SkillTag.SPD_SCALE, SkillTag.IGNORE_DEF),
    recommendedRunes = "Rage / Blade", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3, PvpMode.WGB),
    synergyIds = setOf("chiwu", "tiana", "adriana", "wolyung", "nephthys", "maximilian", "galleon", "savannah"),
    summary = "Deals up to 200% bonus SPD-scaled damage with elemental neutrality—ultimate AO cleaver.", pvpTier = 5
  ),
  Monster(
    id = "iris", name = "Iris", family = "Magic Knight", element = Element.LIGHT, stars = 4,
    baseSpd = 101, baseHp = 10215, baseAtk = 714, baseDef = 604,
    primaryRole = MonsterRole.STRIPPER, secondaryRole = MonsterRole.HEALER,
    tags = setOf(SkillTag.STRIP, SkillTag.HEAL, SkillTag.SILENCE, SkillTag.HEAL_BLOCK),
    recommendedRunes = "Despair / Revenge", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = SIEGE_ALL + PvpMode.AD,
    synergyIds = setOf("carcano", "khmun", "kinki", "molly", "vigor_2a"),
    summary = "AoE strips and heals lowest ally passively on every attack; oppressive on Despair/Revenge.", pvpTier = 5
  ),
  Monster(
    id = "kabilla", name = "Kabilla", family = "Harpy", element = Element.LIGHT, stars = 3,
    baseSpd = 120, baseHp = 8565, baseAtk = 681, baseDef = 483,
    primaryRole = MonsterRole.BOOSTER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.ATB_BOOST, SkillTag.DEF_BREAK),
    recommendedRunes = "Swift / Broken", mainStats = "SPD / HP / HP", turnPriority = 1, boostPercent = 30,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_4STAR, PvpMode.RTA),
    synergyIds = setOf("teon", "lushen", "bastet", "adriana", "sonia", "claire"),
    summary = "Fastest monster in the game (120 base SPD) with 30% ATB boost and anti-crit shield.", pvpTier = 5
  ),
  Monster(
    id = "teon", name = "Teon", family = "Garuda", element = Element.LIGHT, stars = 3, isF2p = true,
    baseSpd = 95, baseHp = 9720, baseAtk = 494, baseDef = 505,
    primaryRole = MonsterRole.BOOSTER, secondaryRole = MonsterRole.REVIVER,
    tags = setOf(SkillTag.ATB_BOOST, SkillTag.ATK_BUFF, SkillTag.REVIVE, SkillTag.HEAL),
    recommendedRunes = "Swift / Fight", mainStats = "SPD / HP / HP", turnPriority = 2, boostPercent = 100,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_4STAR),
    synergyIds = setOf("lushen", "kabilla", "bastet", "leo", "dova"),
    summary = "Resurge 100% ATB + ATK buff + emergency revive for fat-Lushen and speed cleaves.", pvpTier = 4
  ),
  Monster(
    id = "dova", name = "Dova", family = "Harg", element = Element.LIGHT, stars = 4,
    baseSpd = 105, baseHp = 9885, baseAtk = 582, baseDef = 637,
    primaryRole = MonsterRole.BOOSTER, secondaryRole = MonsterRole.SUPPORT,
    tags = setOf(SkillTag.ATB_BOOST, SkillTag.ATK_BUFF, SkillTag.SPD_BUFF, SkillTag.CLEANSE),
    recommendedRunes = "Swift / Fight", mainStats = "SPD / HP / HP", turnPriority = 1, boostPercent = 100,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.AO),
    synergyIds = setOf("lushen", "kaki", "sonia", "claire", "leah"),
    summary = "105 base SPD instant-turn + ATK buff + SPD buff delivery for zero-speed nukers.", pvpTier = 4
  ),
  Monster(
    id = "shamann_2a", name = "Shamann (2A)", family = "Griffon", element = Element.LIGHT, stars = 3, isSecondAwakened = true, isF2p = true,
    baseSpd = 108, baseHp = 9885, baseAtk = 681, baseDef = 637,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.HEAL, SkillTag.DMG_REDUCE, SkillTag.SUSTAIN),
    recommendedRunes = "Rage / Will", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3),
    synergyIds = setOf("fran", "loren", "riley", "bastet"),
    counterIds = setOf("miho_2a", "kinki", "ragdoll", "jultan_2a", "veromos"),
    summary = "Deals double damage to Dark monsters while taking half damage from them—elite Dark killer.", pvpTier = 4
  ),

  // ==================== DARK NAT 4 / 3 / 2A ====================
  Monster(
    id = "miho_2a", name = "Miho (2A)", family = "Martial Cat", element = Element.DARK, stars = 3, isSecondAwakened = true, isF2p = true,
    baseSpd = 119, baseHp = 9555, baseAtk = 714, baseDef = 549,
    primaryRole = MonsterRole.ANTI_CLEAVE, secondaryRole = MonsterRole.BRUISER,
    tags = setOf(SkillTag.REFLECT, SkillTag.STUN, SkillTag.ATB_BOOST, SkillTag.ANTI_CLEAVE, SkillTag.SUSTAIN),
    recommendedRunes = "Vampire / Nemesis", mainStats = "ATK / CD / HP", turnPriority = 4,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.AD, PvpMode.RTA),
    synergyIds = setOf("clara", "triana", "khmun", "carcano", "orion"),
    counterIds = setOf("lushen", "psamathe", "savannah", "leah"),
    summary = "Cannot be killed by critical hits and counter-attacks with vampire heal—solo-wins vs high-CR cleaves.", pvpTier = 4
  ),
  Monster(
    id = "martina", name = "Martina", family = "Boomerang Warrior", element = Element.DARK, stars = 4,
    baseSpd = 104, baseHp = 9885, baseAtk = 823, baseDef = 571,
    primaryRole = MonsterRole.STRIPPER, secondaryRole = MonsterRole.SNIPER,
    tags = setOf(SkillTag.STRIP, SkillTag.DEF_BREAK, SkillTag.STUN, SkillTag.SUSTAIN),
    recommendedRunes = "Violent / Will", mainStats = "SPD / CD / HP", turnPriority = 2,
    strongModes = SIEGE_ALL + PvpMode.RTA,
    synergyIds = setOf("shaina", "triana", "molly", "iris", "vigor_2a"),
    counterIds = setOf("woosa", "aaliyah", "riley", "chloe", "velajuel", "byungchul"),
    summary = "Steals buffs on every twin-attack while Shaina DEF breaks and stuns—legendary MST Siege offense.", pvpTier = 5
  ),
  Monster(
    id = "shaina", name = "Shaina", family = "Chakram Dancer", element = Element.FIRE, stars = 4,
    baseSpd = 103, baseHp = 9720, baseAtk = 812, baseDef = 582,
    primaryRole = MonsterRole.DEF_BREAK, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.STUN),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 24, LeaderScope.ARENA),
    recommendedRunes = "Violent / Will", mainStats = "SPD / CD / HP", turnPriority = 3,
    strongModes = SIEGE_ALL + PvpMode.AO,
    synergyIds = setOf("martina", "triana", "molly", "sabrina", "clara"),
    summary = "24% Arena SPD lead + passive AoE DEF break paired with Martina for unstoppable Siege clears.", pvpTier = 5
  ),
  Monster(
    id = "rob_dark", name = "Vereesa / Dark Robo", family = "ROBO-E65", element = Element.DARK, stars = 4,
    baseSpd = 106, baseHp = 10215, baseAtk = 681, baseDef = 626,
    primaryRole = MonsterRole.STRIPPER, secondaryRole = MonsterRole.CONTROL,
    tags = setOf(SkillTag.STRIP, SkillTag.ATB_REDUCE, SkillTag.STUN),
    recommendedRunes = "Despair / Will", mainStats = "SPD / HP / ACC", turnPriority = 1,
    strongModes = setOf(PvpMode.RTA, PvpMode.SIEGE_4STAR, PvpMode.AO),
    synergyIds = setOf("moore", "haegang", "oliver", "cheongpung", "sagar"),
    summary = "Meta LD4 AoE multi-hit stripper + ATB pushback that cycles into instant Despair stuns.", pvpTier = 5
  ),
  Monster(
    id = "jultan_2a", name = "Jultan (2A)", family = "Werewolf", element = Element.DARK, stars = 3, isSecondAwakened = true, isF2p = true,
    baseSpd = 115, baseHp = 11700, baseAtk = 582, baseDef = 593,
    primaryRole = MonsterRole.BRUISER, secondaryRole = MonsterRole.ANTI_CLEAVE,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.REFLECT, SkillTag.HEAL_BLOCK, SkillTag.STUN, SkillTag.ANTI_CLEAVE),
    recommendedRunes = "Destroy / Revenge", mainStats = "HP / HP / HP", turnPriority = 3,
    strongModes = SIEGE_ALL,
    synergyIds = setOf("eshir_2a", "vigor_2a", "triana", "khmun", "lulu_2a"),
    counterIds = setOf("lushen", "savannah", "carcano", "clara"),
    summary = "Reflects 12% of max HP as pure damage whenever critically hit, plus reliable S1/S2 DEF break.", pvpTier = 4
  ),
  Monster(
    id = "deborah", name = "Deborah", family = "Blacksmith", element = Element.DARK, stars = 4,
    baseSpd = 98, baseHp = 10710, baseAtk = 681, baseDef = 648,
    primaryRole = MonsterRole.SUPPORT, secondaryRole = MonsterRole.CLEAVE_DD,
    tags = setOf(SkillTag.DEF_BREAK, SkillTag.ATK_BUFF, SkillTag.DEF_BUFF),
    recommendedRunes = "Fight / Fight / Will", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3),
    synergyIds = setOf("tiana", "galleon", "pungbaek", "leah", "kaki", "poseidon", "zaiross"),
    summary = "Amplifies DEF break damage reduction by +60% passively—supercharges every cleave team.", pvpTier = 5
  ),
  Monster(
    id = "mirinae", name = "Mirinae", family = "String Master", element = Element.DARK, stars = 4,
    baseSpd = 105, baseHp = 10545, baseAtk = 681, baseDef = 637,
    primaryRole = MonsterRole.SUPPORT, secondaryRole = MonsterRole.CLEAVE_DD,
    tags = setOf(SkillTag.ATK_BUFF, SkillTag.BRAND, SkillTag.HEAL),
    recommendedRunes = "Fight / Fight / Will", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_4STAR),
    synergyIds = setOf("tiana", "galleon", "leah", "kaki", "lushen", "dova"),
    summary = "Passive boosts team damage by +25% and reduces damage taken—premier cleave amplifier.", pvpTier = 4
  ),
  Monster(
    id = "liebli", name = "Liebli", family = "Joker", element = Element.DARK, stars = 4,
    baseSpd = 103, baseHp = 9060, baseAtk = 911, baseDef = 472,
    primaryRole = MonsterRole.BOMBER, secondaryRole = null,
    tags = setOf(SkillTag.BOMB, SkillTag.REFLECT, SkillTag.HEAL_BLOCK),
    recommendedRunes = "Fatal / Will", mainStats = "ATK / ATK / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.AO, PvpMode.SIEGE_4STAR, PvpMode.SIEGE_3V3),
    synergyIds = setOf("seara", "tiana", "giana", "bastet", "adriana", "jeogun"),
    summary = "Highest base ATK bomber (+50% bomb ACC built in)—pair with Seara + Tiana for lethal bomb AO.", pvpTier = 4
  ),
  Monster(
    id = "icares", name = "Icares", family = "Sylphid", element = Element.DARK, stars = 4,
    baseSpd = 104, baseHp = 11850, baseAtk = 582, baseDef = 549,
    primaryRole = MonsterRole.SNIPER, secondaryRole = MonsterRole.HEALER,
    tags = setOf(SkillTag.IGNORE_DEF, SkillTag.HP_SCALE, SkillTag.HEAL, SkillTag.SUSTAIN),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 3,
    strongModes = SIEGE_ALL + PvpMode.RTA,
    synergyIds = setOf("mo_long", "bolverk", "louise", "aaliyah", "riley"),
    counterIds = setOf("kinki", "camilla", "byungchul", "feng_yan"),
    summary = "Steals 50% of her max HP as pure true damage ignoring defense and heals herself for the same.", pvpTier = 4
  ),
  Monster(
    id = "betta", name = "Betta", family = "Mermaid", element = Element.DARK, stars = 4,
    baseSpd = 110, baseHp = 10545, baseAtk = 582, baseDef = 659,
    primaryRole = MonsterRole.REVIVER, secondaryRole = MonsterRole.HEALER,
    tags = setOf(SkillTag.IMMUNITY, SkillTag.HEAL, SkillTag.REVIVE, SkillTag.STRIP, SkillTag.SUSTAIN),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / HP", turnPriority = 2,
    strongModes = SIEGE_ALL + PvpMode.RTA,
    synergyIds = setOf("kinki", "carcano", "byungchul", "feng_yan", "mo_long"),
    summary = "110 base SPD 2-turn Immunity + anti-crit + heal + single-target revive + S1 strip.", pvpTier = 4
  ),
  Monster(
    id = "fei", name = "Fei", family = "Kung Fu Girl", element = Element.DARK, stars = 4,
    baseSpd = 102, baseHp = 9555, baseAtk = 845, baseDef = 549,
    primaryRole = MonsterRole.CLEAVE_DD, secondaryRole = MonsterRole.SNIPER,
    tags = setOf(SkillTag.IGNORE_DEF, SkillTag.DEF_BREAK, SkillTag.STRIP),
    leaderSkill = LeaderSkill(LeaderStat.SPD, 24, LeaderScope.ARENA),
    recommendedRunes = "Rage / Will", mainStats = "SPD / CD / ATK", turnPriority = 3,
    strongModes = setOf(PvpMode.AO, PvpMode.RTA, PvpMode.SIEGE_4STAR),
    synergyIds = setOf("tiana", "bastet", "adriana", "kabilla", "wolyung", "lushen"),
    summary = "24% Arena SPD lead with devastating RNG Ignore DEF Dark Dragon Attack follow-up.", pvpTier = 4
  ),
  Monster(
    id = "thrain_2a", name = "Thrain (2A)", family = "Grim Reaper", element = Element.DARK, stars = 3, isSecondAwakened = true, isF2p = true,
    baseSpd = 106, baseHp = 10050, baseAtk = 714, baseDef = 549,
    primaryRole = MonsterRole.CONTROL, secondaryRole = null,
    tags = setOf(SkillTag.DOT, SkillTag.STUN),
    recommendedRunes = "Violent / Will", mainStats = "SPD / HP / ACC", turnPriority = 3,
    strongModes = setOf(PvpMode.SIEGE_4STAR, PvpMode.AO),
    synergyIds = setOf("sath", "nora", "rica", "amber", "haegang"),
    summary = "Applies AoE DOTs without triggering elemental/revenge counters, then chains AoE stuns.", pvpTier = 4
  )
)
