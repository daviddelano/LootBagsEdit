package dev.lootbags.ascension.mixin;

import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "com.hbm.itempool.ItemPool", remap = false)
abstract class SupplyPoolMixin {
    @Unique
    private static final List<String> ASCENSION_MACHINES = List.of(
            "machine_assembly_machine", "machine_ammo_press", "machine_shredder",
            "machine_centrifuge", "machine_chemical_plant", "machine_refinery",
            "machine_arc_furnace", "machine_assembly_factory", "machine_chemical_factory");

    @Inject(method = "getStack(Ljava/lang/String;Lnet/minecraft/util/RandomSource;)Lnet/minecraft/world/item/ItemStack;",
            at = @At("HEAD"), cancellable = true, require = 0)
    private static void ascension$legacyDraw(String pool, RandomSource random, CallbackInfoReturnable<ItemStack> cir) {
        ascension$machineSupplies(pool, random, cir);
    }

    @Inject(method = "getStack(Ljava/lang/String;Lnet/minecraft/world/level/storage/loot/LootContext;)Lnet/minecraft/world/item/ItemStack;",
            at = @At("HEAD"), cancellable = true, require = 0)
    private static void ascension$contextDraw(String pool, LootContext context, CallbackInfoReturnable<ItemStack> cir) {
        ascension$machineSupplies(pool, context.getRandom(), cir);
    }

    @Unique
    private static void ascension$machineSupplies(String pool, RandomSource random, CallbackInfoReturnable<ItemStack> cir) {
        if (!"POOL_SUPPLIES".equals(pool)) {
            return;
        }
        int start = random.nextInt(ASCENSION_MACHINES.size());
        for (int i = 0; i < ASCENSION_MACHINES.size(); i++) {
            String id = ASCENSION_MACHINES.get((start + i) % ASCENSION_MACHINES.size());
            var item = BuiltInRegistries.ITEM.get(Identifier.fromNamespaceAndPath("hbm", id));
            if (item.isPresent()) {
                cir.setReturnValue(new ItemStack(item.get().value()));
                return;
            }
        }
    }
}
