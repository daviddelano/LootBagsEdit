package dev.lootbags.ascension;

import java.util.List;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

final class LootContents {
    private LootContents() {}

    static List<ItemStack> roll(ServerLevel world, ServerPlayer player, ResourceKey<LootTable> key) {
        var table = world.getServer().reloadableRegistries().getLootTable(key);
        var params = new LootParams.Builder(world)
                .withParameter(LootContextParams.ORIGIN, player.position())
                .withParameter(LootContextParams.THIS_ENTITY, player)
                .withLuck(player.getLuck())
                .create(LootContextParamSets.CHEST);
        return table.getRandomItems(params);
    }
}
