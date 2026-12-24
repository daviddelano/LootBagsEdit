# Loot Bags Tech OP

For Minecraft 26.2 on NeoForge with Mob Loot Bags 2.0. Rewards use weighted pools, and material rolls give random quantities. Compared with the previous version, Common through Rare get **two more rolls**, and Epic through Mythic get **three more**. Common through Legendary keep their normal rewards, roll their original base table again, and get an extra vanilla supply stack. Mythic uses one combined Tech OP pool of **7–12 stacks** per bag. Ascension can add openable supply kits to those rewards.

| Tier | Highlights |
| --- | --- |
| Common | Steel and starter metals, basic swords and sidearms, starter generators and Fluix cable |
| Uncommon | Steel blocks, more ammo, both ammo containers, supply flares, starter machines, and AE2 1k cells |
| Rare | Shotguns and rifles, specialized ammo, weapon and supply flares, machine upgrades, and AE2 4k cells |
| Epic | Advanced firearms, airstrikes, machine supply flares, chemical and power equipment, ME Controller and Drive, and 16k cells |
| Legendary | Heavy weapons and high-tier ammo, airstrikes, nuclear equipment and parts, 64k cells, and level V enchanted gear |
| Mythic | Endgame NTM weapons, advanced ammo and nukes, rare isotopes and metals, AE2 256k cells, Nitro generators, and level X enchanted gear |

The six tiers cover 70 NTM Next gun entries and 24 swords. The loot pool includes native Supply and Weapon Airdrop flares when NTM Next is installed. With Ascension 1.2.0 or later, fire the native Supply Airdrop flare with the NTM flare gun to call a crate of working machines.

NTM building pools include concrete color variants, slabs, stairs, industrial trim, reinforced glass and ducrete, and steel beams. Transcendent and Singularity can roll orbital hardware. Singularity supplies a Soyuz launch pad, rocket, Asteroid Mining Ship, Satellite ID-Chip, cargo landing pad, and drums of jet fuel and oxygen. The launch pad still needs power.

Legendary and Mythic can drop gear with enchantments applied directly. Netherite pickaxes can roll Fortune, Efficiency, and Unbreaking, and Netherite swords can roll Looting, Sharpness, and Unbreaking. These enchantments are V or X depending on tier. The pack raises the relevant vanilla enchantment caps to X world-wide.

Nether and End Mythic bags and Cursed jackpots use the same pool. Locked and Summoning use the Legendary and Epic bonus pools. Hourglass keeps its original contents and rolls the Mythic pool as a bonus. The edited config makes opening instant, gives Cursed bags a 95% chance to roll Mythic loot, and sets new Hourglass bags to ripen in 15–45 seconds.

## Install

1. Use the included `config/mob_loot_bags/bags.json` on a fresh installation. If you already use the earlier config with empty loot table override lists, keep it.
2. Replace the previous loot datapack with the [new ZIP](downloads/lootbags-tech-op.zip) or folder in the save’s `datapacks` folder.
3. Restart the game or server, then use `/datapack list enabled` to check that the pack is active.

The item lists are in `data/lootbags_tech_op/tags/item`. Weights and quantities are in `data/lootbags_tech_op/loot_table`. Optional tag entries allow the loot pack to work with different combinations of tech mods.

For Pufferfish’s Skills 0.19.2 and boosted mob drop rates, use the separate [Loot Bags Overdrive overlay](modpack/README.md).

## Ascension addon

[Loot Bags Ascension](addon/README.md) adds Astral, Transcendent, and Singularity above Mythic. Each tier has its own Looting gate and a Luck bonus, artwork, sounds, and gear. This datapack supplies the addon’s endgame rewards for NTM Next, AE2, Powah, Sophisticated Backpacks, and Iron Chests.
