package net.chiseled.block;

import net.chiseled.Chiseled;
import net.chiseled.references.ModBlockItemIds;
import net.chiseled.utils.StringUtil;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Function;

public class ModBlocks {

    // Register Block
    private static Block register(ResourceKey<Block> id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
        Block block = blockFactory.apply(properties.setId(id));
        Chiseled.LOGGER.info("Registering Block '{}'", StringUtil.getString(block));
        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

    // Register Block & Item
    private static Block register(BlockItemId id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
        Block block = register(id.block(), blockFactory, properties);
        BlockItem blockItem = new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(id.item()));
        Chiseled.LOGGER.info("Registering BlockItem '{}'", StringUtil.getString(block));
        Registry.register(BuiltInRegistries.ITEM, id.item(), blockItem);
        return block;
    }

    public static final Block STONE_SHELF = register(
            ModBlockItemIds.STONE_SHELF,
            StoneShelfBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(BlockSoundSets.STONE)
                    .requiresCorrectToolForDrops()
                    .strength(1.5f, 6)
    );

    public static final Block DEEPSLATE_SHELF = register(
            ModBlockItemIds.DEEPSLATE_SHELF,
            StoneShelfBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(BlockSoundSets.DEEPSLATE)
                    .requiresCorrectToolForDrops()
                    .strength(3, 6)
    );

    public static final Block CHISELED_STONE_SHELF = register(
            ModBlockItemIds.CHISELED_STONE_SHELF,
            StoneShelfBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(BlockSoundSets.STONE)
                    .requiresCorrectToolForDrops()
                    .strength(1.5f, 6)
    );

    public static final Block CHISELED_DEEPSLATE_SHELF = register(
            ModBlockItemIds.CHISELED_DEEPSLATE_SHELF,
            StoneShelfBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(BlockSoundSets.DEEPSLATE_BRICKS)
                    .requiresCorrectToolForDrops()
                    .strength(3.5f, 6)
    );

    public static void initialize() {
        final Block BEFORE = Blocks.LECTERN;
        final Block[] SHELVES = {
                STONE_SHELF,
                CHISELED_STONE_SHELF,
                DEEPSLATE_SHELF,
                CHISELED_DEEPSLATE_SHELF,
        };
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register((creativeTab) -> {
            for (Block shelf : SHELVES) {
                creativeTab.insertBefore(BEFORE.asItem(), shelf.asItem());
            }
        });
    }
}
