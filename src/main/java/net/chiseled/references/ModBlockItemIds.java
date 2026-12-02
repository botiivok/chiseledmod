package net.chiseled.references;

import net.chiseled.Chiseled;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;

public class ModBlockItemIds {
    private static BlockItemId create(String name) {
        Identifier id = Chiseled.id(name);
        return BlockItemId.create(id, id);
    }

    public static final BlockItemId STONE_SHELF = create("stone_shelf");
    public static final BlockItemId DEEPSLATE_SHELF = create("deepslate_shelf");
    public static final BlockItemId CHISELED_STONE_SHELF = create("chiseled_stone_shelf");
    public static final BlockItemId CHISELED_DEEPSLATE_SHELF = create("chiseled_deepslate_shelf");
}
