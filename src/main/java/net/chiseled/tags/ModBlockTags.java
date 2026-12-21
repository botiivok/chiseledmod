package net.chiseled.tags;

import net.chiseled.Chiseled;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModBlockTags {
    private static TagKey<Block> create(final String name) {
        return TagKey.create(Registries.BLOCK, Chiseled.id(name));
    }

    public static final TagKey<Block> STONE_SHELVES = create("stone_shelves");
}
