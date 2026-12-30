package fr.marthym.worldgen.trees;

import fr.marthym.Ethernal;
import net.minecraft.world.level.block.grower.TreeGrower;
import java.util.Optional;

public class ModTreeGrowers {
    public static final TreeGrower LUMINOUS = new TreeGrower(
            Ethernal.MOD_ID + ":luminous",
            Optional.empty(),
            Optional.of(ModConfiguredFeatures.LUMINOUS),
            Optional.empty()
    );

    public static final TreeGrower BERYL = new TreeGrower(
            Ethernal.MOD_ID + ":beryl",
            Optional.empty(),
            Optional.of(ModConfiguredFeatures.BERYL),
            Optional.empty()
    );

    public static final TreeGrower ULUSTRA = new TreeGrower(
            Ethernal.MOD_ID + ":ulustra",
            Optional.empty(),
            Optional.of(ModConfiguredFeatures.ULUSTRA),
            Optional.empty()
    );}
