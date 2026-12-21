package com.example.data.catalog

import com.example.data.model.Monster

object MonsterCatalog {

  val curatedAll: List<Monster> = (
    NAT5_MONSTERS +
      NAT4_AND_BELOW_MONSTERS +
      EXTRA_PVP_MONSTERS +
      EXPANSION_NAT5_MONSTERS +
      EXPANSION_NAT4_MONSTERS
    )
    .distinctBy { it.id }
    .sortedWith(compareByDescending<Monster> { it.pvpTier }.thenByDescending { it.stars }.thenBy { it.name })

  @Volatile
  private var activeAll: List<Monster> = curatedAll

  @Volatile
  private var activeByIdMap: Map<String, Monster> = curatedAll.associateBy { it.id }

  val all: List<Monster>
    get() = activeAll

  /**
   * Merges live Swarfarm monsters (with official portrait URLs and complete roster)
   * with our curated PvP synergy catalog, preserving every curated monster even if omitted.
   */
  fun updateLiveCatalog(liveMonsters: List<Monster>) {
    if (liveMonsters.isEmpty()) return
    val mergedMap = linkedMapOf<String, Monster>()
    // Put live entries first so curated IDs pick up official portraits & latest Lv.40 stats
    liveMonsters.forEach { mergedMap[it.id] = it }
    // Ensure any curated entry missing from live response stays available
    curatedAll.forEach { curated ->
      if (!mergedMap.containsKey(curated.id)) {
        mergedMap[curated.id] = curated
      }
    }
    val sorted = mergedMap.values
      .sortedWith(
        compareByDescending<Monster> { it.pvpTier }
          .thenByDescending { it.stars }
          .thenByDescending { it.imageUrl != null }
          .thenBy { it.name }
      )
    activeAll = sorted
    activeByIdMap = mergedMap
  }

  fun getById(id: String?): Monster? = if (id == null) null else activeByIdMap[id]

  fun getByIds(ids: Collection<String>): List<Monster> = ids.mapNotNull { activeByIdMap[it] }

  /**
   * Popular F2P / fusion / accessible core PvP units so players can tap one button
   * to populate a realistic starter box without tedious manual entry.
   */
  val f2pStarterBoxIds: List<String> = listOf(
    "tesarion", "theomars", "elsharion", "riley", "veromos", "jeanne",
    "gapsoo", "xiong_fei", "sigmarus", "baleygr", "katarina",
    "racuni", "vigor_2a", "lulu_2a", "tractor", "bernard", "megan",
    "kona", "fran", "loren", "eshir_2a", "teon", "jultan_2a",
    "miho_2a", "rina", "copper", "bulldozer", "raoq_2a", "verdehile",
    "harmonia", "sath", "thrain_2a", "tatu", "shamann_2a", "lushen",
    "galleon", "clara", "kaki", "triana", "windy", "khmun", "skogel",
    "belladeon_2a", "darion_2a", "kahli", "spectra_2a", "ramagos_2a",
    "mellia", "baretta", "lapis", "susano", "kro_2a", "naomi_2a", "colleen", "talc"
  ).filter { it in activeByIdMap }

  /**
   * Popular meta defense threats to surface as quick counter-pick chips in the Builder.
   */
  val commonThreatIds: List<String> = listOf(
    "byungchul", "camilla", "vanessa", "psamathe", "nana", "abellio",
    "juno", "karnal", "kinki", "molly", "leo", "woosa",
    "feng_yan", "triton", "clara", "savannah", "carcano", "oliver",
    "manon", "tian_lang", "ragdoll", "halphas", "amduat", "seimei"
  ).filter { it in activeByIdMap }
}
