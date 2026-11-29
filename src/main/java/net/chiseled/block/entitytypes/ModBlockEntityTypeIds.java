package net.chiseled.block.entitytypes;

import net.chiseled.Chiseled;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntityTypeIds {
    private static ResourceKey<BlockEntityType<?>> create(final String name) {
        return ResourceKey.create(Registries.BLOCK_ENTITY_TYPE, Chiseled.id(name));
    }

    public static final ResourceKey<BlockEntityType<?>> STONE_SHELF = create("stone_shelf");
}
