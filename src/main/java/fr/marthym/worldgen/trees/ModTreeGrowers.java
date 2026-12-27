package fr.marthym.worldgen.trees;

import fr.marthym.Ethernal;
import net.minecraft.world.level.block.grower.TreeGrower;
import java.util.Optional;

public class ModTreeGrowers {
    public static final TreeGrower LUMINOUS = new TreeGrower(
            Ethernal.MOD_ID + ":mon_arbre",
            Optional.empty(),
            Optional.of(ModConfiguredFeatures.LUMINOUS),
            Optional.empty()
    );
}
