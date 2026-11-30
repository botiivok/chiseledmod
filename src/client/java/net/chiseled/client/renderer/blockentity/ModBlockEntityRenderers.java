package net.chiseled.client.renderer.blockentity;

import net.chiseled.block.entitytypes.ModBlockEntityTypes;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public class ModBlockEntityRenderers {
    public static void initialize() {
        BlockEntityRenderers.register(ModBlockEntityTypes.STONE_SHELF, StoneShelfRenderer::new);
    }
}