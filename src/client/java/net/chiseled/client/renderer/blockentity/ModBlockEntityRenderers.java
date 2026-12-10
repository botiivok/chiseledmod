package net.chiseled.client.renderer.blockentity;

import net.chiseled.Chiseled;
import net.chiseled.block.entitytypes.ModBlockEntityTypes;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.WritableRegistry;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntityRenderers {
    private static final WritableRegistry<BlockEntityRendererProvider<?, ?>> REGISTRY
            = (WritableRegistry<BlockEntityRendererProvider<?, ?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER;

    private static <T extends BlockEntity, S extends BlockEntityRenderState> void register(
            String name,
            BlockEntityType<? extends T> type,
            BlockEntityRendererProvider<T, S> renderer
    ) {
        Chiseled.LOGGER.info("Registering BlockEntityRenderer '{}:{}'", Chiseled.MOD_ID, name);
        BlockEntityRenderers.register(REGISTRY, type, renderer);
    }

    public static void initialize() {
        register("stone_shelf", ModBlockEntityTypes.STONE_SHELF, StoneShelfRenderer::new);
    }
}
