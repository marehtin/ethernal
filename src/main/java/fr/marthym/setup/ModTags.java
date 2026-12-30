package fr.marthym.setup;

import fr.marthym.Ethernal;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {

    public static class Items {
        public static final TagKey<Item> LUMINOUS_LOGS = create("luminous_logs");
        public static final TagKey<Item> BERYL_LOGS = create("beryl_logs");
        public static final TagKey<Item> ULUSTRA_LOGS = create("ulustra_logs");

        private static TagKey<Item> create(String name) {
            return TagKey.create(Registries.ITEM, Ethernal.MOD.makeID(name));
        }
    }

    public static class Blocks {

        private static TagKey<Block> create(String name) {
            return TagKey.create(Registries.BLOCK, Ethernal.MOD.makeID(name));
        }
    }

}
