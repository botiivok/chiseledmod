package net.chiseled.block.entitytypes;

import net.chiseled.Chiseled;
import net.chiseled.block.ModBlocks;
import net.chiseled.block.entity.StoneShelfBlockEntity;
import net.chiseled.utils.StringUtil;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Set;

public class ModBlockEntityTypes {
    public static void initialize() {}

    private static <T extends BlockEntity> BlockEntityType<T> register(final ResourceKey<BlockEntityType<?>> key, final BlockEntityType.BlockEntitySupplier<? extends T> factory, final Block... validBlocks) {
        Chiseled.LOGGER.info("Registering BlockEntityType '{}'", StringUtil.getString(key));
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, key, new BlockEntityType<>(factory, Set.of(validBlocks)));
    }

    public static final BlockEntityType<StoneShelfBlockEntity> STONE_SHELF = register(
            ModBlockEntityTypeIds.STONE_SHELF,
            StoneShelfBlockEntity::new,
            ModBlocks.STONE_SHELF,
            ModBlocks.DEEPSLATE_SHELF,
            ModBlocks.CHISELED_STONE_SHELF,
            ModBlocks.CHISELED_DEEPSLATE_SHELF
    );
}
