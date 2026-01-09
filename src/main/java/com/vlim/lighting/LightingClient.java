package com.vlim.lighting;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.minecraft.client.MinecraftClient;

public class LightingClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(
                    ClientCommandManager.literal("li")
                            .executes(context -> {
                                summonLightning();
                                return 1;
                            })
            );
        });
    }

    private void summonLightning() {
        MinecraftClient client = MinecraftClient.getInstance();

        if (client.player == null || client.getNetworkHandler() == null) return;

        // Lightning on nearest entity except player
        String command =
                "execute at @p run execute as @e[distance=..10,type=!player,limit=1,sort=nearest] at @s run summon minecraft:lightning_bolt ~ ~ ~";

        client.getNetworkHandler().sendChatCommand(command);
    }
}