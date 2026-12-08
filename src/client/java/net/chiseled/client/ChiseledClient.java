package net.chiseled.client;

import net.chiseled.Chiseled;
import net.chiseled.client.renderer.blockentity.ModBlockEntityRenderers;
import net.fabricmc.api.ClientModInitializer;

public class ChiseledClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Chiseled.LOGGER.info("Initializing client :p");

        Chiseled.LOGGER.info("Initializing ModBlockEntityRenderers...");
        ModBlockEntityRenderers.initialize();

        Chiseled.LOGGER.info("Client-side initialization finished :>");
    }
}
