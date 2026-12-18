# Loot Bags Tech OP

For Minecraft 26.2 on NeoForge with Mob Loot Bags 2.0. The datapack gives each available tech mod its own rolls on top of the normal bag loot, including Nether and End variants.

| Bag | Bonus per installed tech mod |
| --- | --- |
| Common | Two rolls of 8–16 basic materials or components |
| Uncommon | Two rolls of 12–24 upgraded materials or components |
| Rare | Three rolls of 6–12 advanced materials or components |
| Epic and Summoning | Three rolls of machines, network parts, or power equipment |
| Legendary and Locked | Three rolls of high-end equipment |
| Mythic and Hourglass | Four rolls of endgame rewards, including Nitro reactors, AE2 256k parts, and NTM quantum electronics |

The edited config makes opening instant and gives Cursed bags a 95% chance to roll Mythic loot. Newly started Hourglass bags ripen in 15–45 seconds. Locked bags use the Diamond Key.

## Install

1. Replace the instance or server's `config/mob_loot_bags/bags.json` with the file from this repo.
2. Copy the `datapacks/lootbags-tech-op` folder into the save's `datapacks` folder. You can also put a ZIP with `pack.mcmeta` at its root in that folder.
3. Restart the game or server. In a running world, use `/reload` to load the datapack and then `/lootbags reload` to reload the config and refresh loot previews.
4. Use `/datapack list enabled` to check that the pack is active, then open a bag to check the bonus drops. One missing tech mod leaves its reward pool empty.

The item lists are in `data/lootbags_tech_op/tags/item` inside the datapack. Each tier's roll counts and stack sizes are in `data/lootbags_tech_op/loot_table`.
