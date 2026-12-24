# Loot Bags Overdrive modpack overlay

This overlay is for an existing Minecraft 26.2 NeoForge installation. The ZIP contains configs and datapacks. Install the mod JARs and their dependencies through your launcher. Use a NeoForge 26.2 build accepted by every installed mod.

- Mob Loot Bags 2.0, NTM Next for 26.2, Applied Energistics 2 for 26.2, and Powah for 26.2
- Pufferfish’s Skills **0.19.2** for 26.2
- The dependencies listed by those releases, including NTM Next’s Crankshaft dependency

## Install

1. Copy the ZIP's `config/mob_loot_bags` files into the instance or server `config/mob_loot_bags` folder. Keep a copy of any settings you want to merge back. The supplied `drops.json` raises the base mob drop rates, boosts spawners, and reduces pity thresholds.
2. Copy both ZIPs from the overlay's `datapacks` folder into the target world's `datapacks` directory. Replace the previous Loot Bags Tech OP datapack if installed. Server operators install the datapacks once in the server world.
3. Restart the server or reopen the world. Run `/datapack list enabled` and open Pufferfish’s Skills to find the **Loot Bags Overdrive** tab. Both datapacks are needed for the full setup.

## Skills

Kill XP-dropping mobs and mine ores with the proper tool to earn skill points. The tree includes up to +22 Luck, extra health, armor, stronger mining, and two bag perks. **Scavenger** gives a 55% chance at an additional bag from eligible kills. **Quartermaster** gives one every eligible kill and has a 45% chance to give another, with better tier weights. These are extra bags alongside the normal Mob Loot Bags system.

**Radiation Ward** keeps NTM Next’s Rad-X effect active while unlocked. NTM applies Rad-X’s standard resistance. **Prospector** and **Fortune X** reward Netherite pickaxes with Fortune, Efficiency, and Unbreaking V and X respectively. Mining efficiency bonuses apply passively.

Ascension 1.1.0 or later bundles this tree automatically when Pufferfish’s Skills is installed. The category and perk IDs are shared with the standalone pack. If you already use Ascension 1.1.0 or later, the loot datapack is the only additional pack you need.

The [skill-tree ZIP](../downloads/lootbags-overdrive-skills.zip) can also be installed separately in a world that already has the loot datapack and the required mods. Keep it zipped in the world’s `datapacks` folder. If the Overdrive tab is missing, check `/datapack list enabled` after joining that world.

With Ascension 1.3.0 or later, run `/overdrive` after joining a world. The command opens the Skills screen when the category is loaded and reports when Pufferfish’s Skills or the category is missing.
