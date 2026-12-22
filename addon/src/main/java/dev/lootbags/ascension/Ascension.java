package dev.lootbags.ascension;

import dev.lootbags.ascension.DropPolicy.Tier;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.gamerules.GameRules;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(Ascension.ID)
public final class Ascension {
    static final String ID = "lootbags_ascension";
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ID);
    private static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, ID);
    private static final Map<Tier, DeferredItem<AscendedBag>> BAGS = new EnumMap<>(Tier.class);
    private static final Map<Tier, DeferredHolder<SoundEvent, SoundEvent>> REVEALS = new EnumMap<>(Tier.class);
    private static final ResourceKey<Enchantment> BAGBOUND = enchantment("bagbound");
    private static final ResourceKey<Enchantment> HOARDER = enchantment("hoarder");
    private static final Identifier MYTHIC = Identifier.fromNamespaceAndPath("mob_loot_bags", "mythiclootbag");

    static {
        for (Tier tier : Tier.values()) {
            BAGS.put(tier, ITEMS.registerItem(tier.id + "_bag", properties -> new AscendedBag(properties, tier),
                    properties -> properties.stacksTo(16)));
            REVEALS.put(tier, SOUNDS.register("reveal." + tier.id, SoundEvent::createVariableRangeEvent));
        }
    }

    public Ascension(IEventBus modBus) {
        ITEMS.register(modBus);
        SOUNDS.register(modBus);
        modBus.addListener(Ascension::addCreativeItems);
        NeoForge.EVENT_BUS.addListener(Ascension::dropBags);
    }

    static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(ID, path);
    }

    static SoundEvent reveal(Tier tier) {
        return REVEALS.get(tier).get();
    }

    private static ResourceKey<Enchantment> enchantment(String path) {
        return ResourceKey.create(Registries.ENCHANTMENT, id(path));
    }

    private static void addCreativeItems(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            for (Tier tier : Tier.values()) {
                event.accept(new ItemStack(BAGS.get(tier).get()));
            }
        }
    }

    private static void dropBags(LivingDropsEvent event) {
        var victim = event.getEntity();
        if (!(victim.level() instanceof ServerLevel level)
                || !(event.getSource().getEntity() instanceof ServerPlayer killer)
                || !level.getGameRules().get(GameRules.MOB_DROPS)
                || !(victim instanceof Enemy || victim.getType().getCategory() == MobCategory.MONSTER)) {
            return;
        }
        int looting = level(killer, level, Enchantments.LOOTING);
        int bagbound = level(killer, level, BAGBOUND);
        int rank = DropPolicy.rank(looting, killer.getLuck(), bagbound, level.getRandom().nextDouble());
        if (rank < 0) {
            return;
        }
        int count = DropPolicy.copies(level(killer, level, HOARDER));
        Item item;
        if (rank == 0) {
            var mythic = BuiltInRegistries.ITEM.get(MYTHIC);
            if (mythic.isEmpty()) {
                return;
            }
            item = mythic.get().value();
        } else {
            item = BAGS.get(Tier.values()[rank - 1]).get();
        }
        var drop = new ItemEntity(level, victim.getX(), victim.getY() + 0.35, victim.getZ(), new ItemStack(item, count));
        drop.setDefaultPickUpDelay();
        event.getDrops().add(drop);
    }

    private static int level(ServerPlayer player, ServerLevel world, ResourceKey<Enchantment> key) {
        return world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(key)
                .map(holder -> EnchantmentHelper.getEnchantmentLevel(holder, player)).orElse(0);
    }
}
