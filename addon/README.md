# Loot Bags Ascension

A Java 25 addon for **Minecraft 26.2**, **NeoForge 26.2.0.95 or newer in the 26.2 series**, and **Mob Loot Bags 2.0**. Download the [compiled addon JAR](../downloads/lootbags-ascension-1.0.1.jar) and install it on the client and server alongside Mob Loot Bags. Install the updated Loot Bags Tech OP datapack in the world to enable the modded rewards. The addon supplies its vanilla loot tables, item art, and sounds itself.

| New tier | Minimum Looting | Minimum Luck | Base chance per eligible hostile kill | Enchanted gear |
| --- | ---: | ---: | ---: | ---: |
| Astral | 5 | 8 | 0.40% | XII |
| Transcendent | 8 | 16 | 0.18% | XVIII |
| Singularity | 10 | 22 | 0.06% | XXV |

Each kill can naturally award at most one tier. Higher-tier chances are evaluated first, and surplus Looting and Luck raise the chances. Eligible kills must be credited to a player and follow the mob-drops game rule. Natural and enchanted Ascension drops are independent of the base mod’s bag rolls. The optional Overdrive skill tree can supply +22 Luck. Existing Legendary and Mythic gear can supply the Looting levels.

**Bagbound I** guarantees at least a Mythic bag on each eligible kill. Levels II, III, and IV target Astral, Transcendent, and Singularity respectively. When a player falls short of the target’s Luck or Looting requirement, the guarantee uses the highest eligible tier. **Hoarder I–III** adds one to three copies of the awarded bag. Ascension swords can drop with both enchantments and the required Looting already applied.

Open the new bag in your hand to receive its loot, see its particle burst, and hear its tier’s reveal. Excess loot drops at your feet. The three tiers have original cyan, gold, and violet bag textures and distinct synthesized reveal sounds.

Singularity guarantees a full enchanted Netherite armor set, sword, pickaxe, and elytra. With the companion datapack, each installed tech mod gets a kit in addition to its oversized random pools. Kits include ME Controllers, Drives, 256k storage, cable and quantum networking parts for AE2, Nitro reactors and distribution for Powah, NTM Next processing machinery and rare materials, Netherite Backpacks and upgrades, and Crystal or Obsidian Chests.

## Build

With Java 25 installed, run `./gradlew build` from the `addon` directory. The checked Gradle wrapper downloads Gradle 9.2.1. The resulting JAR is under `build/libs`. A build needs access to the Gradle Plugin Portal, NeoForge Maven, and Mojang’s Minecraft download services.
