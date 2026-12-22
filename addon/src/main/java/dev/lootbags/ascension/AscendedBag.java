package dev.lootbags.ascension;

import dev.lootbags.ascension.DropPolicy.Tier;
import java.util.function.Consumer;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

final class AscendedBag extends Item {
    private final Tier tier;
    private final ResourceKey<LootTable> tableKey;

    AscendedBag(Properties properties, Tier tier) {
        super(properties);
        this.tier = tier;
        tableKey = ResourceKey.create(Registries.LOOT_TABLE, Ascension.id("bags/" + tier.id));
    }

    @Override
    public Component getName(ItemStack stack) {
        return super.getName(stack).copy().withColor(tier.color);
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
                                Consumer<Component> tooltip, TooltipFlag flag) {
        tooltip.accept(Component.translatable("tooltip.lootbags_ascension.open"));
        tooltip.accept(Component.translatable("tooltip.lootbags_ascension.requirements",
                tier.requiredLooting, tier.requiredLuck).withColor(tier.color));
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!(level instanceof ServerLevel world) || !(player instanceof ServerPlayer receiver)) {
            return InteractionResult.SUCCESS;
        }
        var origin = receiver.position();
        var table = world.getServer().reloadableRegistries().getLootTable(tableKey);
        var params = new LootParams.Builder(world)
                .withParameter(LootContextParams.ORIGIN, origin)
                .withParameter(LootContextParams.THIS_ENTITY, receiver)
                .withLuck(receiver.getLuck())
                .create(LootContextParamSets.CHEST);
        var loot = table.getRandomItems(params);
        if (loot.isEmpty()) {
            receiver.sendOverlayMessage(Component.translatable("tooltip.lootbags_ascension.empty"));
            return InteractionResult.FAIL;
        }

        var bag = receiver.getItemInHand(hand);
        if (!receiver.getAbilities().instabuild) {
            bag.shrink(1);
        }
        for (ItemStack reward : loot) {
            receiver.getInventory().add(reward);
            if (!reward.isEmpty()) {
                receiver.drop(reward, false);
            }
        }
        int intensity = 14 + 14 * tier.ordinal();
        world.sendParticles(new DustParticleOptions(tier.color, 1.5F),
                origin.x, origin.y + 1, origin.z, intensity * 2, 0.65, 0.6, 0.65, 0.08);
        world.sendParticles(ParticleTypes.END_ROD,
                origin.x, origin.y + 1, origin.z, intensity, 0.7, 0.6, 0.7, 0.16);
        world.playSound(null, origin.x, origin.y, origin.z, Ascension.reveal(tier), SoundSource.PLAYERS, 0.95F, 1.0F);
        receiver.sendOverlayMessage(Component.translatable("message.lootbags_ascension.opened",
                Component.translatable("item.lootbags_ascension." + tier.id + "_bag"), loot.size()).withColor(tier.color));
        return InteractionResult.SUCCESS;
    }
}
