package fr.marthym.blocks;

import fr.marthym.Ethernal;
import fr.marthym.setup.ModTags;
import fr.marthym.worldgen.trees.ModTreeGrowers;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.lcc.sollib.api.common.registry.data.block.BlockModel;
import net.lcc.sollib.api.common.registry.holder.BlockHolder;
import net.lcc.sollib.api.common.registry.holder.WoodSetHolder;
import net.lcc.sollib.core.Identifier;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Supplier;

import static fr.marthym.Ethernal.MOD_ID;

public class ModBlocks {

    private static BlockHolder register(String name, Supplier<Block> block) {
        return Ethernal.MOD.register(BlockHolder.class, name, block);
    }

    // Block Settings
    private static FabricBlockSettings copy(FabricBlockSettings original) {
        return FabricBlockSettings.copyOf(original);
    }

    private static FabricBlockSettings copy(Block original) {
        return FabricBlockSettings.copyOf(original);
    }
    
    private static final FabricBlockSettings luminousWoodMaterial =
                copy(Blocks.OAK_LOG).mapColor(MapColor.TERRACOTTA_WHITE);
    private static final FabricBlockSettings luminousPlankMaterial =
            copy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_ORANGE);
    private static final FabricBlockSettings luminousPassableMaterial =
            copy(Blocks.OAK_SIGN).mapColor(MapColor.COLOR_ORANGE);
    private static final FabricBlockSettings luminousRoseLeafMaterial =
            copy(Blocks.OAK_LEAVES).mapColor(MapColor.COLOR_MAGENTA);
    private static final FabricBlockSettings luminousOrangeLeafMaterial =
            copy(Blocks.OAK_LEAVES).mapColor(MapColor.COLOR_ORANGE);
    private static final FabricBlockSettings luminousYellowLeafMaterial =
            copy(Blocks.OAK_LEAVES).mapColor(MapColor.COLOR_YELLOW);
    

    public static final BlockSetType luminousSetType = new BlockSetType("luminous");
    public static final WoodType luminousWoodType = new WoodTypeBuilder().register(Ethernal.MOD.makeID("luminous"), luminousSetType);



    public static void register() {
        LUMINOUS.getTrapdoor().cutout();
    }

    public static final BlockHolder ETHERNIUM_ORE =
            Ethernal.MOD.register(BlockHolder.class, "ethernium_ore", () -> new Block(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
    )).withItem().withModel(BlockModel.CUBE);
    public static final BlockHolder DEEPSLATE_ETHERNIUM_ORE =
            Ethernal.MOD.register(BlockHolder.class, "deepslate_ethernium_ore", () -> new Block(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
    )).withItem().withModel(BlockModel.CUBE);

    // BOIS LUMINOUS
    public static final WoodSetHolder LUMINOUS =
            Ethernal.MOD.register(WoodSetHolder.class, "luminous",
            WoodSetHolder.of(
                    luminousSetType,
                    luminousWoodType,
                    luminousWoodMaterial,
                    luminousPlankMaterial,
                    luminousPassableMaterial,
                    ModTags.Items.LUMINOUS_LOGS
            ));


    public static final BlockHolder ROSE_LUMINOUS_LEAVES = register("rose_luminous_leaves",
            () -> new LeavesBlock(luminousRoseLeafMaterial))
            .withTags(BlockTags.LEAVES, BlockTags.MINEABLE_WITH_HOE)
            .withItem(it -> it.withTags(ItemTags.LEAVES))
            .withFlammability(5, 30)
            .withModel(BlockModel.CUBE).cutout();

    public static final BlockHolder ORANGE_LUMINOUS_LEAVES = register("orange_luminous_leaves",
            () -> new LeavesBlock(luminousOrangeLeafMaterial))
            .withTags(BlockTags.LEAVES, BlockTags.MINEABLE_WITH_HOE)
            .withItem(it -> it.withTags(ItemTags.LEAVES))
            .withFlammability(5, 30)
            .withModel(BlockModel.CUBE).cutout();

    public static final BlockHolder YELLOW_LUMINOUS_LEAVES = register("yellow_luminous_leaves",
            () -> new LeavesBlock(luminousYellowLeafMaterial))
            .withTags(BlockTags.LEAVES, BlockTags.MINEABLE_WITH_HOE)
            .withItem(it -> it.withTags(ItemTags.LEAVES))
            .withFlammability(5, 30)
            .withModel(BlockModel.CUBE).cutout();

    public static final BlockHolder LUMINOUS_SAPLING = register("luminous_sapling",
            () -> new SaplingBlock(ModTreeGrowers.LUMINOUS, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)))
            .withModel(BlockModel.CROSS).cutout()
            .withTags(BlockTags.SAPLINGS)
            .withItem(it -> it.withTags(ItemTags.SAPLINGS))
            .dropsSelf();

    public static final BlockHolder POTTED_PREAM_SAPLING = register("potted_luminous_sapling",
            () -> Blocks.flowerPot(LUMINOUS_SAPLING.get()))
            .withModel(BlockModel.CROSS_POTTED).cutout()
            .withTags(BlockTags.FLOWER_POTS);
    private static Block registerBlock(String name, Block block) {
        ResourceLocation id = Identifier.of(MOD_ID, name);
        Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(block, new Item.Properties()));
        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

}
