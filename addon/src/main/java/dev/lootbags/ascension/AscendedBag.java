package dev.lootbags.ascension;

import dev.lootbags.ascension.DropPolicy.Tier;
import java.util.function.Consumer;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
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

    Tier tier() {
        return tier;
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
        tooltip.accept(Component.translatable("tooltip.lootbags_ascension.crafting").withColor(tier.color));
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        player.startUsingItem(hand);
        return InteractionResult.CONSUME;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity user) {
        return 24 + 6 * tier.ordinal();
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return ItemUseAnimation.BOW;
    }

    @Override
    public void onUseTick(Level level, LivingEntity user, ItemStack stack, int remaining) {
        if (level instanceof ServerLevel world && remaining % 2 == 0) {
            int duration = getUseDuration(stack, user);
            RevealEffects.charge(world, user, tier, duration - remaining, duration);
        }
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity user) {
        if (!(level instanceof ServerLevel world) || !(user instanceof ServerPlayer player)) {
            return stack;
        }
        var origin = player.position();
        var table = world.getServer().reloadableRegistries().getLootTable(tableKey);
        var params = new LootParams.Builder(world)
                .withParameter(LootContextParams.ORIGIN, origin)
                .withParameter(LootContextParams.THIS_ENTITY, player)
                .withLuck(player.getLuck())
                .create(LootContextParamSets.CHEST);
        var loot = table.getRandomItems(params);
        if (loot.isEmpty()) {
            player.sendOverlayMessage(Component.translatable("tooltip.lootbags_ascension.empty"));
            return stack;
        }

        int scattered = RevealEffects.scatter(world, origin.add(0, 0.9, 0), loot);
        if (scattered == 0) {
            return stack;
        }
        if (!player.getAbilities().instabuild) {
            stack.shrink(1);
        }
        RevealEffects.burst(world, origin, tier);
        player.sendOverlayMessage(Component.translatable("message.lootbags_ascension.opened",
                Component.translatable("item.lootbags_ascension." + tier.id + "_bag"), scattered).withColor(tier.color));
        return stack;
    }
}
