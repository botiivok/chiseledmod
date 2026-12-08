package net.chiseled;

import net.chiseled.block.ModBlocks;
import net.chiseled.block.entitytypes.ModBlockEntityTypes;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Chiseled implements ModInitializer {
    public static final String MOD_ID = "chiseled";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        LOGGER.info("Hai :3");

        LOGGER.info("Initializing ModBlocks...");
        ModBlocks.initialize();

        LOGGER.info("Initializing ModBlockEntityTypes...");
        ModBlockEntityTypes.initialize();

        LOGGER.info("Initialization finished ^_^");
    }
}
