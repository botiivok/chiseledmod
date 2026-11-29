package net.chiseled.client.renderer.blockentity;

import com.google.common.collect.Maps;
import net.chiseled.block.entitytypes.ModBlockEntityTypes;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Map;

public class ModBlockEntityRenderers {
    private static final Map<BlockEntityType<?>, BlockEntityRendererProvider<?, ?>> PROVIDERS = Maps.newHashMap();

    public static void initialize() {
        BlockEntityRenderers.register(ModBlockEntityTypes.STONE_SHELF, StoneShelfRenderer::new);
    }
}