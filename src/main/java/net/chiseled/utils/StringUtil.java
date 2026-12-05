package net.chiseled.utils;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;

final public class StringUtil {
    public static String getString(Block block) {
        return block.getName().getString().replace("block.", "").replace('.', ':');
    }

    public static String getString(ResourceKey<?> key) {
        return key.identifier().toLanguageKey().replace('.', ':');
    }
}
