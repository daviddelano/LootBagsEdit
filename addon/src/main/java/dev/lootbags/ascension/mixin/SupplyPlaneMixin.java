package dev.lootbags.ascension.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(targets = "com.hbm.entity.logic.EntityC130", remap = false)
abstract class SupplyPlaneMixin {
    @Unique
    private static final List<String> ASCENSION_MACHINES = List.of(
            "machine_assembly_machine", "machine_ammo_press", "machine_shredder",
            "machine_centrifuge", "machine_chemical_plant", "machine_refinery",
            "machine_arc_furnace", "machine_assembly_factory", "machine_chemical_factory");

    @WrapOperation(method = "tick", at = @At(value = "INVOKE",
            target = "Lcom/hbm/itempool/ItemPool;getStack(Ljava/lang/String;Lnet/minecraft/util/RandomSource;)Lnet/minecraft/world/item/ItemStack;"),
            require = 0)
    private ItemStack ascension$machineSupplies(String pool, RandomSource random, Operation<ItemStack> original) {
        if (!pool.equals("POOL_SUPPLIES")) {
            return original.call(pool, random);
        }
        int start = random.nextInt(ASCENSION_MACHINES.size());
        for (int i = 0; i < ASCENSION_MACHINES.size(); i++) {
            String id = ASCENSION_MACHINES.get((start + i) % ASCENSION_MACHINES.size());
            var item = BuiltInRegistries.ITEM.get(Identifier.fromNamespaceAndPath("hbm", id));
            if (item.isPresent()) {
                return new ItemStack(item.get().value());
            }
        }
        return original.call(pool, random);
    }
}
