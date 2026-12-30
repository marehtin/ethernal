package fr.marthym.blocks;

import fr.marthym.Ethernal;
import fr.marthym.setup.ModTags;
import fr.marthym.worldgen.trees.ModTreeGrowers;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.lcc.sollib.api.common.registry.data.block.BlockModel;
import net.lcc.sollib.api.common.registry.holder.BlockHolder;
import net.lcc.sollib.api.common.registry.holder.WoodSetHolder;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Supplier;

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

    public static final BlockSetType berylSetType = new BlockSetType("beryl");
    public static final WoodType berylWoodType = new WoodTypeBuilder().register(Ethernal.MOD.makeID("beryl"), berylSetType);

    public static final BlockSetType ulustraSetType = new BlockSetType("ulustra");
    public static final WoodType ulustraWoodType = new WoodTypeBuilder().register(Ethernal.MOD.makeID("ulustra"), ulustraSetType);

    private static final FabricBlockSettings berylWoodMaterial =
            copy(Blocks.OAK_LOG).mapColor(MapColor.COLOR_BROWN);
    private static final FabricBlockSettings berylPlankMaterial =
            copy(Blocks.OAK_PLANKS).mapColor(MapColor.TERRACOTTA_GREEN);
    private static final FabricBlockSettings berylPassableMaterial =
            copy(Blocks.OAK_SIGN).mapColor(MapColor.TERRACOTTA_GREEN);
    private static final FabricBlockSettings berylLeafMaterial =
            copy(Blocks.OAK_LEAVES).mapColor(MapColor.TERRACOTTA_ORANGE);

    private static final FabricBlockSettings ulustraWoodMaterial =
            copy(Blocks.OAK_LOG).mapColor(MapColor.COLOR_BROWN);
    private static final FabricBlockSettings ulustraPlankMaterial =
            copy(Blocks.OAK_PLANKS).mapColor(MapColor.COLOR_LIGHT_BLUE);
    private static final FabricBlockSettings ulustraPassableMaterial =
            copy(Blocks.OAK_SIGN).mapColor(MapColor.COLOR_LIGHT_BLUE);
    private static final FabricBlockSettings ulustraLeafMaterial =
            copy(Blocks.OAK_LEAVES).mapColor(MapColor.COLOR_PURPLE);

    public static void register() {
        LUMINOUS.getTrapdoor().cutout();
        ULUSTRA.getTrapdoor().cutout();
        BERYL.getTrapdoor().cutout();


        BLIGHTED_STONE_STAIRS.getItem().withTags(ItemTags.STAIRS);
        BLIGHTED_STONE_SLAB.getItem().withTags(ItemTags.SLABS);
        BLIGHTED_STONE_WALL.getItem().withTags(ItemTags.WALLS);

        BLIGHTED_ROCK_STAIRS.getItem().withTags(ItemTags.STAIRS);
        BLIGHTED_ROCK_SLAB.getItem().withTags(ItemTags.SLABS);
        BLIGHTED_ROCK_WALL.getItem().withTags(ItemTags.WALLS);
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

    public static final BlockHolder POTTED_LUMINOUS_SAPLING = register("potted_luminous_sapling",
            () -> Blocks.flowerPot(LUMINOUS_SAPLING.get()))
            .withModel(BlockModel.CROSS_POTTED).cutout()
            .withTags(BlockTags.FLOWER_POTS);

    // BOIS BERYL
    public static final WoodSetHolder BERYL =
            Ethernal.MOD.register(WoodSetHolder.class, "beryl",
                    WoodSetHolder.of(
                            berylSetType,
                            berylWoodType,
                            berylWoodMaterial,
                            berylPlankMaterial,
                            berylPassableMaterial,
                            ModTags.Items.BERYL_LOGS
                    ));


    public static final BlockHolder BERYL_LEAVES = register("beryl_leaves",
            () -> new LeavesBlock(berylLeafMaterial))
            .withTags(BlockTags.LEAVES, BlockTags.MINEABLE_WITH_HOE)
            .withItem(it -> it.withTags(ItemTags.LEAVES))
            .withFlammability(5, 30)
            .cutout();

    public static final BlockHolder BERYL_SAPLING = register("beryl_sapling",
            () -> new SaplingBlock(ModTreeGrowers.BERYL, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)))
            .withModel(BlockModel.CROSS).cutout()
            .withTags(BlockTags.SAPLINGS)
            .withItem(it -> it.withTags(ItemTags.SAPLINGS))
            .dropsSelf();

    public static final BlockHolder POTTED_BERYL_SAPLING = register("potted_beryl_sapling",
            () -> Blocks.flowerPot(BERYL_SAPLING.get()))
            .withModel(BlockModel.CROSS_POTTED).cutout()
            .withTags(BlockTags.FLOWER_POTS);

    // BOIS BERYL
    public static final WoodSetHolder ULUSTRA =
            Ethernal.MOD.register(WoodSetHolder.class, "ulustra",
                    WoodSetHolder.of(
                            ulustraSetType,
                            ulustraWoodType,
                            ulustraWoodMaterial,
                            ulustraPlankMaterial,
                            ulustraPassableMaterial,
                            ModTags.Items.ULUSTRA_LOGS
                    ));


    public static final BlockHolder ULUSTRA_LEAVES = register("ulustra_leaves",
            () -> new LeavesBlock(ulustraLeafMaterial))
            .withTags(BlockTags.LEAVES, BlockTags.MINEABLE_WITH_HOE)
            .withItem(it -> it.withTags(ItemTags.LEAVES))
            .withFlammability(5, 30)
            .withModel(BlockModel.CUBE).cutout();

    public static final BlockHolder ULUSTRA_SAPLING = register("ulustra_sapling",
            () -> new SaplingBlock(ModTreeGrowers.ULUSTRA, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)))
            .withModel(BlockModel.CROSS).cutout()
            .withTags(BlockTags.SAPLINGS)
            .withItem(it -> it.withTags(ItemTags.SAPLINGS))
            .dropsSelf();

    public static final BlockHolder POTTED_ULUSTRA_SAPLING = register("potted_ulustra_sapling",
            () -> Blocks.flowerPot(ULUSTRA_SAPLING.get()))
            .withModel(BlockModel.CROSS_POTTED).cutout()
            .withTags(BlockTags.FLOWER_POTS);

    public static final BlockHolder ULUSTRA_FRUIT =
            Ethernal.MOD.register(BlockHolder.class, "ulustra_fruit", () -> new Block(
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.CRIMSON_STEM)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops()
                            .strength(0.25F, 1.0F)
            )).withItem().withModel(BlockModel.CUBE);

    public static final BlockHolder BLIGHTED_GRASS_BLOCK = Ethernal.MOD.register(BlockHolder.class, "blighted_grass_block", () ->
            new BlightedGrassBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT)
                            .mapColor(MapColor.COLOR_BROWN)
                            .sound(SoundType.MOSS)
            )).withItem().withTags(BlockTags.DIRT, BlockTags.MINEABLE_WITH_SHOVEL);

    public static final BlockHolder ETHER_SOIL = Ethernal.MOD.register(BlockHolder.class, "ether_soil", () ->
            new Block(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT)
                            .mapColor(MapColor.COLOR_BROWN)
                            .sound(SoundType.ROOTED_DIRT)
            )).withItem().withModel(BlockModel.CUBE).withTags(BlockTags.DIRT, BlockTags.MINEABLE_WITH_SHOVEL);

    public static final BlockHolder BLIGHTED_STONE = Ethernal.MOD.register(BlockHolder.class, "blighted_stone", () ->
            new Block(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE)
                            .mapColor(MapColor.COLOR_ORANGE)
            )).withItem().withModel(BlockModel.CUBE).withTags(BlockTags.MINEABLE_WITH_PICKAXE);

    public static final BlockHolder BLIGHTED_STONE_STAIRS = Ethernal.MOD.register(BlockHolder.class, "blighted_stone_stairs", () ->
            new StairBlock(
                    BLIGHTED_STONE.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(BLIGHTED_STONE.get())
            )).withItem().withModel(BlockModel.STAIRS).withTags(BlockTags.STAIRS, BlockTags.MINEABLE_WITH_PICKAXE);

    public static final BlockHolder BLIGHTED_STONE_SLAB = Ethernal.MOD.register(BlockHolder.class, "blighted_stone_slab", () ->
            new SlabBlock(
                    BlockBehaviour.Properties.ofFullCopy(BLIGHTED_STONE.get())
            )).withItem().withModel(BlockModel.SLAB).withTags(BlockTags.SLABS, BlockTags.MINEABLE_WITH_PICKAXE);

    public static final BlockHolder BLIGHTED_STONE_WALL = Ethernal.MOD.register(BlockHolder.class, "blighted_stone_wall", () ->
            new WallBlock(
                    BlockBehaviour.Properties.ofFullCopy(BLIGHTED_STONE.get())
            )).withItem().withModel(BlockModel.WALL).withTags(BlockTags.WALLS, BlockTags.MINEABLE_WITH_PICKAXE);

    public static final BlockHolder BLIGHTED_ROCK = Ethernal.MOD.register(BlockHolder.class, "blighted_rock", () ->
            new Block(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLED_DEEPSLATE)
            )).withItem().withModel(BlockModel.CUBE).withTags(BlockTags.MINEABLE_WITH_PICKAXE);

    public static final BlockHolder BLIGHTED_ROCK_STAIRS = Ethernal.MOD.register(BlockHolder.class, "blighted_rock_stairs", () ->
            new StairBlock(
                    BLIGHTED_ROCK.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(BLIGHTED_ROCK.get())
            )).withItem().withModel(BlockModel.STAIRS).withTags(BlockTags.STAIRS, BlockTags.MINEABLE_WITH_PICKAXE);

    public static final BlockHolder BLIGHTED_ROCK_SLAB = Ethernal.MOD.register(BlockHolder.class, "blighted_rock_slab", () ->
            new SlabBlock(
                    BlockBehaviour.Properties.ofFullCopy(BLIGHTED_ROCK.get())
            )).withItem().withModel(BlockModel.SLAB).withTags(BlockTags.SLABS, BlockTags.MINEABLE_WITH_PICKAXE);

    public static final BlockHolder BLIGHTED_ROCK_WALL = Ethernal.MOD.register(BlockHolder.class, "blighted_rock_wall", () ->
            new WallBlock(
                    BlockBehaviour.Properties.ofFullCopy(BLIGHTED_ROCK.get())
            )).withItem().withModel(BlockModel.WALL).withTags(BlockTags.WALLS, BlockTags.MINEABLE_WITH_PICKAXE);


}
