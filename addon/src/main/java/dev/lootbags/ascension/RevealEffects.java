package dev.lootbags.ascension;

import dev.lootbags.ascension.DropPolicy.Tier;
import java.util.List;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

final class RevealEffects {
    private static final double FULL_TURN = Math.PI * 2;
    private static final double SPIRAL_STEP = Math.PI * (3 - Math.sqrt(5));

    private RevealEffects() {}

    static void charge(ServerLevel world, LivingEntity user, Tier tier, int elapsed, int duration) {
        double progress = elapsed / (double) duration;
        double angle = progress * FULL_TURN * 2;
        double radius = 0.6 + 0.65 * progress;
        Vec3 center = user.position().add(0, 0.7 + progress * 0.6, 0);
        ring(world, new DustParticleOptions(tier.color, 0.75F + (float) progress),
                center, radius, angle, 10);
        var orb = user.getEyePosition().add(user.getLookAngle().scale(0.85));
        world.sendParticles(ParticleTypes.ENCHANT, orb.x, orb.y - 0.2, orb.z, 8,
                0.25, 0.25, 0.25, 0.09);
        if (elapsed % 6 == 0) {
            world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.AMETHYST_BLOCK_CHIME,
                    SoundSource.PLAYERS, 0.55F, 0.65F + (float) progress * 1.02F);
        }
    }

    static int scatter(ServerLevel world, Vec3 origin, List<ItemStack> loot) {
        int spawned = 0;
        double offset = world.getRandom().nextDouble() * FULL_TURN;
        for (int i = 0; i < loot.size(); i++) {
            ItemStack stack = loot.get(i);
            if (stack.isEmpty()) {
                continue;
            }
            double angle = offset + i * SPIRAL_STEP;
            double speed = 0.32 + world.getRandom().nextDouble() * 0.38;
            double up = 0.48 + world.getRandom().nextDouble() * 0.37;
            ItemEntity entity = new ItemEntity(world, origin.x, origin.y, origin.z, stack);
            entity.setDeltaMovement(Math.cos(angle) * speed, up, Math.sin(angle) * speed);
            entity.setDefaultPickUpDelay();
            if (world.addFreshEntity(entity)) {
                spawned++;
            }
        }
        return spawned;
    }

    static void burst(ServerLevel world, Vec3 origin, Tier tier) {
        int rank = tier.ordinal();
        float size = 1.35F + 0.3F * rank;
        var dust = new DustParticleOptions(tier.color, size);
        Vec3 center = origin.add(0, 0.95, 0);
        for (int i = 0; i < 3; i++) {
            ring(world, dust, origin.add(0, 0.15 + 0.52 * i, 0),
                    0.85 + i * (0.75 + rank * 0.3), i * 0.4, 18 + 6 * rank);
        }
        for (int i = 0; i < 20 + 8 * rank; i++) {
            double y = center.y + i * 0.18;
            world.sendParticles(dust, center.x, y, center.z, 1, 0.12, 0.1, 0.12, 0.01);
        }
        world.sendParticles(ParticleTypes.EXPLOSION, center.x, center.y, center.z, 1, 0, 0, 0, 0);
        world.sendParticles(ParticleTypes.FIREWORK, center.x, center.y, center.z,
                30 + rank * 20, 0.6, 0.7, 0.6, 0.22);
        world.sendParticles(ParticleTypes.END_ROD, center.x, center.y, center.z,
                24 + rank * 16, 0.7, 0.8, 0.7, 0.22);
        world.sendParticles(ParticleTypes.REVERSE_PORTAL, center.x, center.y, center.z,
                22 + rank * 12, 0.7, 0.8, 0.7, 0.12);
        world.playSound(null, origin.x, origin.y, origin.z, Ascension.reveal(tier), SoundSource.PLAYERS, 1.0F, 1.0F);
    }

    static void kitBurst(ServerLevel world, Vec3 origin, int color) {
        Vec3 center = origin.add(0, 0.75, 0);
        var dust = new DustParticleOptions(color, 1.0F);
        ring(world, dust, center, 1.1, 0, 20);
        world.sendParticles(ParticleTypes.FIREWORK, center.x, center.y, center.z, 24, 0.35, 0.5, 0.35, 0.15);
        world.playSound(null, origin.x, origin.y, origin.z, SoundEvents.AMETHYST_BLOCK_CHIME,
                SoundSource.PLAYERS, 0.8F, 0.75F);
    }

    static void beam(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof ItemEntity entity)
                || !entity.level().isClientSide()
                || (entity.tickCount + entity.getId()) % 4 != 0
                || !(entity.getItem().getItem() instanceof AscendedBag bag)
                || (!entity.onGround() && entity.getDeltaMovement().lengthSqr() > 0.04)) {
            return;
        }

        int rank = bag.tier().ordinal();
        var world = entity.level();
        var rng = world.getRandom();
        var glow = new DustParticleOptions(bag.tier().color, 1.1F + rank * 0.25F);
        double bottom = entity.getY() + 0.35;
        double height = 4.2 + rank * 1.4;
        int points = 13 + rank * 5;
        for (int i = 0; i < points; i++) {
            double y = bottom + (i + rng.nextDouble()) * height / points;
            world.addParticle(glow, entity.getX() + rng.nextGaussian() * 0.055, y,
                    entity.getZ() + rng.nextGaussian() * 0.055, 0, 0, 0);
        }
        double time = world.getGameTime() * 0.13;
        for (int i = 0; i < 3; i++) {
            double theta = time + i * FULL_TURN / 3;
            world.addParticle(glow, entity.getX() + Math.cos(theta) * 0.34, bottom,
                    entity.getZ() + Math.sin(theta) * 0.34, 0, 0, 0);
        }
        world.addParticle(ParticleTypes.END_ROD, entity.getX(),
                bottom + rng.nextDouble() * height, entity.getZ(), 0, 0.04, 0);
    }

    private static void ring(ServerLevel world, DustParticleOptions dust, Vec3 center,
                             double radius, double angle, int points) {
        for (int i = 0; i < points; i++) {
            double theta = angle + i * FULL_TURN / points;
            world.sendParticles(dust, center.x + Math.cos(theta) * radius, center.y,
                    center.z + Math.sin(theta) * radius, 1, 0, 0, 0, 0);
        }
    }
}
