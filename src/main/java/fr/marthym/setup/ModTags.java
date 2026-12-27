package fr.marthym.setup;

import fr.marthym.Ethernal;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {

    public static class Items {
        public static final TagKey<Item> LUMINOUS_LOGS = create("luminous_logs");

        private static TagKey<Item> create(String name) {
            return TagKey.create(Registries.ITEM, Ethernal.MOD.makeID(name));
        }
    }

    public static class Blocks {
        public static final TagKey<Block> LUMINOUS_LOGS = create("luminous_logs");

        private static TagKey<Block> create(String name) {
            return TagKey.create(Registries.BLOCK, Ethernal.MOD.makeID(name));
        }
    }

}
