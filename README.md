# Loot Bags Tech OP

For Minecraft 26.2 on NeoForge with Mob Loot Bags 2.0. Each bag tier has a weighted reward pool. Material rolls award a random quantity, and mods compete for the same rolls.

| Bag | Possible rewards |
| --- | --- |
| Common | Steel ingots, copper and aluminium wires, analog circuits, and basic tech parts |
| Uncommon | Steel blocks, integrated circuits, AE2 1k item cells, and Blazing crystals |
| Rare | Dense wires, military-grade circuits, sidearms, ammo, AE2 4k item cells, and Niotic crystals |
| Epic and Summoning | Utility machines, weapons, ammo, isotopes, AE2 16k item cells, and Spirited crystals |
| Legendary and Locked | High-end machines, weapons, AE2 64k item cells, Nitro crystals, and level V gear |
| Mythic | Endgame machines, weapons, ammo, ordnance parts, radioactive isotopes, Schrabidium and Euphemium, AE2 256k item cells, Nitro crystals, and level X gear |

Common through Legendary retain their original bag loot and roll for bonus rewards. A bonus roll can come up empty. Locked and Summoning bags use the Legendary and Epic bonus pools respectively. Hourglass bags keep their original contents and roll from the Mythic pool as a bonus.

A Mythic bag rolls **4–9 reward stacks total**, including vanilla rewards. Material stacks can contain multiple items. Overworld, Nether, and End Mythic bags and Cursed jackpots share that same pool. Other datapacks or mods can modify the result independently.

Legendary and Mythic can roll gear with enchantments applied directly. A Netherite pickaxe can drop with Fortune, Efficiency, and Unbreaking, and a Netherite sword can drop with Looting, Sharpness, and Unbreaking. Netherite axes, shovels, and bows are also in the pool. Their enchantments are level V in Legendary and level X in Mythic. The pack still raises those six vanilla enchantment caps to X world-wide.

The edited config makes opening instant and gives Cursed bags a 95% chance to roll Mythic loot. Newly started Hourglass bags ripen in 15–45 seconds. Locked bags use the Diamond Key.

## Install

1. Use the included `config/mob_loot_bags/bags.json` on a fresh installation. If you already use the earlier config with empty loot table override lists, keep it.
2. Replace the previous datapack with the new ZIP or folder in the save's `datapacks` folder.
3. Restart the game or server, then use `/datapack list enabled` to check that the pack is active.

The item lists are in `data/lootbags_tech_op/tags/item`. Each pool's weights and quantities are in `data/lootbags_tech_op/loot_table`. Missing tech mods are handled through optional tag entries.
