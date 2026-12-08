package net.chiseled.client;

import net.chiseled.client.renderer.blockentity.ModBlockEntityRenderers;
import net.fabricmc.api.ClientModInitializer;

public class ChiseledClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModBlockEntityRenderers.initialize();
    }
}