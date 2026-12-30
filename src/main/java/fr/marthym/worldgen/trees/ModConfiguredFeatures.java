package fr.marthym.worldgen.trees;

import fr.marthym.Ethernal;
import net.lcc.sollib.core.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public class ModConfiguredFeatures {

    public static final ResourceKey<ConfiguredFeature<?, ?>> LUMINOUS =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    Identifier.of(Ethernal.MOD_ID, "luminous")
            );

    public static final ResourceKey<ConfiguredFeature<?, ?>> BERYL =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    Identifier.of(Ethernal.MOD_ID, "beryl")
            );

    public static final ResourceKey<ConfiguredFeature<?, ?>> ULUSTRA =
            ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    Identifier.of(Ethernal.MOD_ID, "ulustra")
            );
}
