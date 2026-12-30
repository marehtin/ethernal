package fr.marthym.items;

import fr.marthym.Ethernal;
import fr.marthym.blocks.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModItemGroups {

    public static final ResourceKey<CreativeModeTab> ETHERNAL_TAB_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), ResourceLocation.fromNamespaceAndPath(Ethernal.MOD_ID, "ethernal_tab"));
    public static final CreativeModeTab ETHERNAL_TAB = FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModBlocks.ETHERNIUM_ORE.getItem().get()))
            .title(Component.translatable("ethernal.creative_tab"))
            .build();

    public static void register(){
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, ETHERNAL_TAB_KEY, ETHERNAL_TAB);
        ItemGroupEvents.modifyEntriesEvent(ETHERNAL_TAB_KEY).register(itemGroup -> {
            itemGroup.accept(ModBlocks.ETHERNIUM_ORE.getItem().get());

            ModBlocks.LUMINOUS.addToBuildingTab((a, b) -> itemGroup.accept(b));
            ModBlocks.LUMINOUS.addToFunctionalTab((a, b) -> itemGroup.accept(b));
            itemGroup.accept(ModBlocks.LUMINOUS_SAPLING.get());
            itemGroup.accept(ModBlocks.ROSE_LUMINOUS_LEAVES.get());
            itemGroup.accept(ModBlocks.ORANGE_LUMINOUS_LEAVES.get());
            itemGroup.accept(ModBlocks.YELLOW_LUMINOUS_LEAVES.get());
            itemGroup.accept(ModItems.LUMINOUS_BOAT);
            itemGroup.accept(ModItems.LUMINOUS_CHEST_BOAT);

            ModBlocks.BERYL.addToBuildingTab((a, b) -> itemGroup.accept(b));
            ModBlocks.BERYL.addToFunctionalTab((a, b) -> itemGroup.accept(b));
            itemGroup.accept(ModBlocks.BERYL_SAPLING.get());
            itemGroup.accept(ModBlocks.BERYL_LEAVES.get());
            itemGroup.accept(ModItems.BERYL_BOAT);
            itemGroup.accept(ModItems.BERYL_CHEST_BOAT);

            ModBlocks.ULUSTRA.addToBuildingTab((a, b) -> itemGroup.accept(b));
            ModBlocks.ULUSTRA.addToFunctionalTab((a, b) -> itemGroup.accept(b));
            itemGroup.accept(ModBlocks.ULUSTRA_SAPLING.get());
            itemGroup.accept(ModBlocks.ULUSTRA_LEAVES.get());
            itemGroup.accept(ModBlocks.ULUSTRA_FRUIT.get());
            itemGroup.accept(ModItems.ULUSTRA_BOAT);
            itemGroup.accept(ModItems.ULUSTRA_CHEST_BOAT);


            itemGroup.accept(ModBlocks.BLIGHTED_GRASS_BLOCK.get());
            itemGroup.accept(ModBlocks.ETHER_SOIL.get());
            itemGroup.accept(ModBlocks.BLIGHTED_STONE.get());
            itemGroup.accept(ModBlocks.BLIGHTED_STONE_SLAB.get());
            itemGroup.accept(ModBlocks.BLIGHTED_STONE_STAIRS.get());
            itemGroup.accept(ModBlocks.BLIGHTED_STONE_WALL.get());
            itemGroup.accept(ModBlocks.BLIGHTED_ROCK.get());
            itemGroup.accept(ModBlocks.BLIGHTED_ROCK_SLAB.get());
            itemGroup.accept(ModBlocks.BLIGHTED_ROCK_STAIRS.get());
            itemGroup.accept(ModBlocks.BLIGHTED_ROCK_WALL.get());

        });
    }

}
