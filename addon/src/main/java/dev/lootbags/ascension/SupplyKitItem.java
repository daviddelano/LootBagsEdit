package dev.lootbags.ascension;

import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootTable;

final class SupplyKitItem extends Item {
    private final SupplyKit kit;
    private final ResourceKey<LootTable> table;

    SupplyKitItem(Properties properties, SupplyKit kit) {
        super(properties);
        this.kit = kit;
        table = ResourceKey.create(Registries.LOOT_TABLE, Ascension.id("kits/" + kit.id));
    }

    @Override
    public Component getName(ItemStack stack) {
        return super.getName(stack).copy().withColor(kit.color);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
                                Consumer<Component> tooltip, TooltipFlag flag) {
        tooltip.accept(Component.translatable("tooltip.lootbags_ascension.kit.open").withStyle(ChatFormatting.GRAY));
        if (kit.radioactive) {
            tooltip.accept(Component.translatable("tooltip.lootbags_ascension.kit.radioactive")
                    .withStyle(ChatFormatting.RED, ChatFormatting.BOLD));
        }
        if (!kit.isAvailable()) {
            tooltip.accept(Component.translatable("tooltip.lootbags_ascension.kit.missing_mod", kit.requiredMod)
                    .withStyle(ChatFormatting.YELLOW));
        }
    }

    @Override
    public InteractionResult use(Level level, Player user, InteractionHand hand) {
        if (!(level instanceof ServerLevel world) || !(user instanceof ServerPlayer player)) {
            return InteractionResult.SUCCESS;
        }
        if (!kit.isAvailable()) {
            player.sendOverlayMessage(Component.translatable("tooltip.lootbags_ascension.kit.missing_mod", kit.requiredMod));
            return InteractionResult.FAIL;
        }

        var stack = player.getItemInHand(hand);
        var origin = player.position();
        var loot = LootContents.roll(world, player, table);
        int scattered = RevealEffects.scatter(world, origin.add(0, 0.75, 0), loot);
        if (scattered == 0) {
            player.sendOverlayMessage(Component.translatable("tooltip.lootbags_ascension.empty"));
            return InteractionResult.FAIL;
        }
        if (!player.getAbilities().instabuild) {
            stack.shrink(1);
        }
        RevealEffects.kitBurst(world, origin, kit.color);
        player.sendOverlayMessage(Component.translatable("message.lootbags_ascension.opened",
                Component.translatable("item.lootbags_ascension." + kit.id), scattered).withColor(kit.color));
        return InteractionResult.SUCCESS;
    }
}
