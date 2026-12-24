package dev.lootbags.ascension;

import java.util.Locale;
import net.neoforged.fml.ModList;

enum SupplyKit {
    VANILLA_FIELD(null, 0xB4CC87),
    VANILLA_WORKSHOP(null, 0xE6A66A),
    VANILLA_FOUNDRY(null, 0xF4C260),
    VANILLA_DIAMOND(null, 0x61D7E0),
    VANILLA_ENDGAME(null, 0xDF8CFF),
    NTM_WORKSHOP("hbm", 0xB9AC7C),
    NTM_INDUSTRIAL("hbm", 0xE3A369),
    NTM_PRECISION("hbm", 0xEDBB55),
    NTM_ORBITAL("hbm", 0x9AE6E8, true),
    NTM_ISOTOPES_NATURAL("hbm", 0xBDDD60, true),
    NTM_ISOTOPES_REACTOR("hbm", 0x9DDC54, true),
    NTM_ISOTOPES_TRANSURANIC("hbm", 0x7CF879, true),
    NTM_ISOTOPES_EXOTIC("hbm", 0xDBFF60, true),
    NTM_FLUIDS_FUEL("hbm", 0x6EB4CE),
    NTM_FLUIDS_PROCESS("hbm", 0x6EC9E9),
    NTM_FLUIDS_COOLING("hbm", 0x83E4EF),
    NTM_FLUIDS_ORBITAL("hbm", 0xAFECFF),
    AE2_STARTER("ae2", 0xA38CEF),
    AE2_EXPANSION("ae2", 0xCF99FF),
    POWAH_STARTER("powah", 0x86D99E),
    POWAH_HARDENED("powah", 0xE5AA5B),
    POWAH_SPIRITED("powah", 0x9CD86C),
    POWAH_NITRO("powah", 0xFF7663);

    final String id = "kit_" + name().toLowerCase(Locale.ROOT);
    final String requiredMod;
    final int color;
    final boolean radioactive;

    SupplyKit(String requiredMod, int color) {
        this(requiredMod, color, false);
    }

    SupplyKit(String requiredMod, int color, boolean radioactive) {
        this.requiredMod = requiredMod;
        this.color = color;
        this.radioactive = radioactive;
    }

    boolean isAvailable() {
        return requiredMod == null || ModList.get().isLoaded(requiredMod);
    }
}
