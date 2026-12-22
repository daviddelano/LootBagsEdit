package dev.lootbags.ascension;

/** Ranks 1–3 are Ascension bags. Rank 0 is a Mob Loot Bags Mythic bag. */
final class DropPolicy {
    private DropPolicy() {}

    enum Tier {
        ASTRAL("astral", 0x57E8F0, 5, 8, 0.0040),
        TRANSCENDENT("transcendent", 0xFFBE59, 8, 16, 0.0018),
        SINGULARITY("singularity", 0xDF76FF, 10, 22, 0.0006);

        final String id;
        final int color;
        final int requiredLooting;
        final int requiredLuck;
        final double chance;

        Tier(String id, int color, int requiredLooting, int requiredLuck, double chance) {
            this.id = id;
            this.color = color;
            this.requiredLooting = requiredLooting;
            this.requiredLuck = requiredLuck;
            this.chance = chance;
        }

        boolean eligible(int looting, double luck) {
            return looting >= requiredLooting && luck >= requiredLuck;
        }
    }

    private static final Tier[] TIERS = Tier.values();

    /** Returns -1 when neither the natural roll nor Bagbound awards a bag. */
    static int rank(int looting, double luck, int bagbound, double roll) {
        int natural = -1;
        int eligibleRank = 0;
        double threshold = 0;
        for (int index = TIERS.length - 1; index >= 0; index--) {
            Tier tier = TIERS[index];
            if (!tier.eligible(looting, luck)) {
                continue;
            }
            int rank = index + 1;
            eligibleRank = Math.max(eligibleRank, rank);
            double surplus = (looting - tier.requiredLooting) + (luck - tier.requiredLuck) / 4;
            threshold += tier.chance * (1 + Math.min(3, surplus * 0.12));
            if (natural < 0 && roll < threshold) {
                natural = rank;
            }
        }
        if (bagbound <= 0) {
            return natural;
        }
        int guarantee = Math.min(eligibleRank, bagbound - 1);
        return Math.max(natural, guarantee);
    }

    static int copies(int hoarder) {
        return 1 + Math.clamp(hoarder, 0, 3);
    }
}
