package dev.lootbags.ascension;

import com.mojang.logging.LogUtils;
import java.util.Optional;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import org.slf4j.Logger;

final class OverdriveCommand {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final Identifier CATEGORY = Identifier.fromNamespaceAndPath("lootbags_overdrive", "overdrive");

    private OverdriveCommand() {}

    static void register(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("overdrive")
                .executes(context -> open(context.getSource().getPlayerOrException())));
    }

    private static int open(ServerPlayer player) {
        if (!ModList.get().isLoaded("puffish_skills")) {
            player.sendSystemMessage(Component.translatable("message.lootbags_ascension.skills.missing"));
            return 0;
        }
        try {
            // Keep Pufferfish optional while using its public entry points when present.
            Class<?> api = Class.forName("net.puffish.skillsmod.api.SkillsAPI");
            var category = (Optional<?>) api.getMethod("getCategory", Identifier.class).invoke(null, CATEGORY);
            if (category.isEmpty()) {
                player.sendSystemMessage(Component.translatable("message.lootbags_ascension.skills.unloaded"));
                return 0;
            }
            api.getMethod("openScreen", ServerPlayer.class).invoke(null, player);
            return 1;
        } catch (ReflectiveOperationException | LinkageError exception) {
            LOGGER.warn("Could not open the Overdrive skill screen through Pufferfish's Skills", exception);
            player.sendSystemMessage(Component.translatable("message.lootbags_ascension.skills.api_error"));
            return 0;
        }
    }
}
