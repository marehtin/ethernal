package fr.marthym.worldgen.trees;

import fr.marthym.Ethernal;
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

    public static void register() {
    }

}
