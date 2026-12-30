package fr.marthym.worldgen.trees;

import fr.marthym.Ethernal;
import fr.marthym.worldgen.trees.trunk.BranchTrunkPlacer;
import fr.marthym.worldgen.trees.foliage.CloudFoliagePlacer;
import fr.marthym.worldgen.trees.foliage.GradientWeepingFoliagePlacer;
import fr.marthym.worldgen.trees.foliage.WeepingFoliagePlacer;
import fr.marthym.worldgen.trees.trunk.BifurcatedTrunkPlacer;
import fr.marthym.worldgen.trees.trunk.WideTrunkPlacer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

public class ModTreePlacers {

    public static final TrunkPlacerType<WideTrunkPlacer> WIDE_TRUNK_PLACER =
            Registry.register(
                    BuiltInRegistries.TRUNK_PLACER_TYPE,
                    ResourceLocation.fromNamespaceAndPath(Ethernal.MOD_ID, "wide_trunk_placer"),
                    new TrunkPlacerType<>(WideTrunkPlacer.CODEC)
            );

    public static final TrunkPlacerType<BifurcatedTrunkPlacer> BIFURCATED_TRUNK_PLACER =
            Registry.register(
                    BuiltInRegistries.TRUNK_PLACER_TYPE,
                    ResourceLocation.fromNamespaceAndPath(Ethernal.MOD_ID, "bifurcated_trunk_placer"),
                    new TrunkPlacerType<>(BifurcatedTrunkPlacer.CODEC)
            );

    public static final TrunkPlacerType<BranchTrunkPlacer> BRANCH_TRUNK_PLACER =
            Registry.register(
                    BuiltInRegistries.TRUNK_PLACER_TYPE,
                    ResourceLocation.fromNamespaceAndPath(Ethernal.MOD_ID, "branch_trunk_placer"),
                    new TrunkPlacerType<>(BranchTrunkPlacer.CODEC)
            );

    public static final FoliagePlacerType<WeepingFoliagePlacer> WEEPING_FOLIAGE_PLACER =
            Registry.register(
                    BuiltInRegistries.FOLIAGE_PLACER_TYPE,
                    ResourceLocation.fromNamespaceAndPath(Ethernal.MOD_ID, "weeping_foliage_placer"),
                    new FoliagePlacerType<>(WeepingFoliagePlacer.CODEC)
            );

    public static final FoliagePlacerType<GradientWeepingFoliagePlacer> GRADIENT_WEEPING_FOLIAGE_PLACER =
            Registry.register(
                    BuiltInRegistries.FOLIAGE_PLACER_TYPE,
                    ResourceLocation.fromNamespaceAndPath(Ethernal.MOD_ID, "gradient_weeping_foliage_placer"),
                    new FoliagePlacerType<>(GradientWeepingFoliagePlacer.CODEC)
            );

    public static final FoliagePlacerType<CloudFoliagePlacer> CLOUD_FOLIAGE_PLACER =
            Registry.register(
                    BuiltInRegistries.FOLIAGE_PLACER_TYPE,
                    ResourceLocation.fromNamespaceAndPath(Ethernal.MOD_ID, "cloud_foliage_placer"),
                    new FoliagePlacerType<>(CloudFoliagePlacer.CODEC)
            );

    public static void register() {
    }

}
