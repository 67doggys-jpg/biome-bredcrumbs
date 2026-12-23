package dev.starter.biomebreadcrumbs;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.biome.Biome;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class BiomeBreadcrumbs implements ModInitializer {
    private static final Map<UUID, ResourceLocation> LAST_BIOME = new HashMap<>();

    @Override
    public void onInitialize() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                ResourceLocation currentBiome = player.level()
                        .getBiome(player.blockPosition())
                        .unwrapKey()
                        .map(key -> key.location())
                        .orElse(null);

                if (currentBiome == null) {
                    continue;
                }

                ResourceLocation previousBiome = LAST_BIOME.put(player.getUUID(), currentBiome);

                // The first observation initializes the tracker without sending a notification.
                if (previousBiome != null && !previousBiome.equals(currentBiome)) {
                    player.displayClientMessage(
                            Component.literal("✦ New biome: " + readableName(currentBiome)),
                            true
                    );
                }
            }
        });

        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) ->
                LAST_BIOME.remove(handler.player.getUUID())
        );
    }

    private static String readableName(ResourceLocation biomeId) {
        String path = biomeId.getPath().replace('_', ' ');
        String[] words = path.split(" ");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (word.isEmpty()) continue;
            if (!result.isEmpty()) result.append(' ');
            result.append(Character.toUpperCase(word.charAt(0)));
            if (word.length() > 1) result.append(word.substring(1));
        }

        return result.toString();
    }
}
