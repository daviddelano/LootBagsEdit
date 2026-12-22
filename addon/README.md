# Loot Bags Ascension

A Java 25 addon for **Minecraft 26.2**, **NeoForge 26.2.0.95 or newer in the 26.2 series**, and **Mob Loot Bags 2.0**. Download the [compiled addon JAR](../downloads/lootbags-ascension-1.2.0.jar) and install it on the client and server alongside Mob Loot Bags. Install the updated Loot Bags Tech OP datapack in the world to enable the modded rewards. The addon supplies its vanilla loot tables, item art, and sounds itself.

| New tier | Minimum Looting | Base chance per eligible hostile kill | Enchanted gear |
| --- | ---: | ---: | ---: |
| Astral | 5 | 4.0% | XII |
| Transcendent | 8 | 2.4% | XVIII |
| Singularity | 10 | 1.2% | XXV |

Each kill can naturally award at most one tier. Higher-tier chances are evaluated first, and surplus Looting and Luck raise the chances. Eligible kills must be credited to a player and follow the mob-drops game rule. Natural and enchanted Ascension drops are independent of the base mod’s bag rolls. The optional Overdrive skill tree can supply +22 Luck. Existing Legendary and Mythic gear can supply the Looting levels.

**Bagbound I** guarantees at least a Mythic bag on each eligible kill. Levels II, III, and IV target Astral, Transcendent, and Singularity respectively. When a player falls short of the target’s Looting requirement, the guarantee uses the highest eligible tier. **Hoarder I–III** adds one to three copies of the awarded bag. Ascension swords can drop with both enchantments and the required Looting already applied.

Craft four Mythic bags into one Astral bag, four Astral into one Transcendent, and four Transcendent into one Singularity. Use a 2×2 square in the inventory or crafting table. Looting unlocks natural drops and Luck boosts the odds. Anyone can craft and open the bags.

Hold Use to open one bag. The bag changes pose as it charges, and releasing Use early cancels the opening. When it bursts, all rewards launch as item entities and can be picked up. Loose Ascension bags display a tier-colored loot beam, and the credited player gets a chat notice on a mob drop.

Pufferfish’s Skills 0.19.2 loads **Loot Bags Overdrive** directly from Ascension when both mods are installed. An existing standalone Overdrive datapack can be disabled after upgrading. The category ID and skill IDs stay the same. NTM Next is optional. When present, the Radiation Ward skill keeps Rad-X active.

Singularity guarantees a full enchanted Netherite armor set, sword, pickaxe, and elytra. With the companion datapack, each installed tech mod gets a kit in addition to its oversized random pools. Kits include ME Controllers, Drives, 256k storage, cable and quantum networking parts for AE2, Nitro reactors and distribution for Powah, NTM Next processing machinery and rare materials, Netherite Backpacks and upgrades, and Crystal or Obsidian Chests.

## Build

With Java 25 installed, run `./gradlew build` from the `addon` directory. The checked Gradle wrapper downloads Gradle 9.2.1. The resulting JAR is under `build/libs`. NTM Next is optional. Its native 26mm Supply Airdrop flare uses its own flare gun and parachute crate. Ascension replaces the supply-plane rolls with working machines from the NTM Next 1.0.0 registry. Weapon flares keep their native payload.

A build needs access to the Gradle Plugin Portal, NeoForge Maven, and Mojang’s Minecraft download services.
