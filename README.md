# Loot Bags Tech OP

For Minecraft 26.2 on NeoForge with Mob Loot Bags 2.0. The datapack gives each available tech mod its own rolls on top of the normal bag loot, including Nether and End variants.

| Bag | NTM Next highlights | Guaranteed AE2 item storage cell | Guaranteed Powah crystals |
| --- | --- | --- | --- |
| Common | 8–16 steel ingots guaranteed, plus rolls for copper, aluminium, and steel wire or analog circuits | — | — |
| Uncommon | 4–8 steel blocks guaranteed, plus rolls for dense copper wire, gold wire, and integrated circuits | 1k | 12–24 Blazing |
| Rare | Steel and titanium blocks, dense gold, titanium, and tungsten wire, or military-grade circuits | 4k | 10–20 Niotic |
| Epic and Summoning | Machines, advanced control units, and dense niobium or magnetized tungsten wire | 16k | 8–16 Spirited |
| Legendary and Locked | High-end machines, versatile integrated circuits, and dense BSCCO or Schrabidium wire | 64k | 4–8 Nitro |
| Mythic and Hourglass | Endgame machines, quantum electronics, and dense Dineutronium wire | 256k | 8–16 Nitro |

Each installed tech mod also has its regular tier rolls. AE2 equipment such as the ME Drive and Powah equipment such as Nitro reactors still appear in those pools.

With NTM Next installed, every Mythic reward roll gives 4–12 Schrabidium nuggets and 1–3 Euphemium nuggets, plus a 50% chance for 1–3 Schrabidium ingots. This includes the Mythic loot from Hourglass bags and Cursed bag jackpots.

Legendary rewards also give one random level V book, and Mythic rewards give one random level X book. The book pool includes Fortune, Looting, Efficiency, Unbreaking, Sharpness, and Power. The datapack raises the maximum level of those six vanilla enchantments to X so anvils can apply the books at full strength. The higher caps are world-wide and can also affect other sources that use the maximum level.

The edited config makes opening instant and gives Cursed bags a 95% chance to roll Mythic loot. Newly started Hourglass bags ripen in 15–45 seconds. Locked bags use the Diamond Key.

## Install

1. Replace the instance or server's `config/mob_loot_bags/bags.json` with the file from this repo.
2. Copy the `datapacks/lootbags-tech-op` folder into the save's `datapacks` folder. You can also put a ZIP with `pack.mcmeta` at its root in that folder.
3. Restart the game or server. In a running world, use `/reload` to load the datapack and then `/lootbags reload` to reload the config and refresh loot previews.
4. Use `/datapack list enabled` to check that the pack is active, then open a bag to check the bonus drops. One missing tech mod leaves its reward pool empty.

When updating an existing installation to this version, restart or reopen the world to load the enchantment registry changes.

The item lists are in `data/lootbags_tech_op/tags/item` inside the datapack. Each tier's roll counts and stack sizes are in `data/lootbags_tech_op/loot_table`.
