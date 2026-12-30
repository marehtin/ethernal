package fr.marthym.worldgen.trees.foliage;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fr.marthym.worldgen.trees.ModTreePlacers;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;

public class WeepingFoliagePlacer extends FoliagePlacer {
    public static final MapCodec<WeepingFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec(instance ->
            foliagePlacerParts(instance).and(instance.group(
                    Codec.intRange(1, 8).fieldOf("droop_length").forGetter(p -> p.droopLength),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("droop_chance").forGetter(p -> p.droopChance)
            )).apply(instance, WeepingFoliagePlacer::new)
    );

    private final int droopLength;
    private final float droopChance;

    public WeepingFoliagePlacer(IntProvider radius, IntProvider offset, int droopLength, float droopChance) {
        super(radius, offset);
        this.droopLength = droopLength;
        this.droopChance = droopChance;
    }

    @Override
    protected FoliagePlacerType<?> type() {
        return ModTreePlacers.WEEPING_FOLIAGE_PLACER;
    }

    @Override
    protected void createFoliage(
            LevelSimulatedReader level,
            FoliageSetter blockSetter,
            RandomSource random,
            TreeConfiguration config,
            int maxFreeTreeHeight,
            FoliageAttachment attachment,
            int foliageHeight,
            int foliageRadius,
            int offset
    ) {
        BlockPos center = attachment.pos().above(offset);
        int radius = foliageRadius + attachment.radiusOffset();

        // Génère un dôme aplati irrégulier
        for (int y = -1; y <= 2; y++) {
            int layerRadius = y == 2 ? radius - 2 : (y == 1 ? radius - 1 : radius);
            if (layerRadius < 1) continue;

            for (int x = -layerRadius; x <= layerRadius; x++) {
                for (int z = -layerRadius; z <= layerRadius; z++) {
                    double dist = Math.sqrt(x * x + z * z);
                    if (dist <= layerRadius + (random.nextFloat() * 0.6F - 0.3F)) {
                        BlockPos pos = center.offset(x, y, z);
                        tryPlaceLeaf(level, blockSetter, random, config, pos);

                        // Effet pleureur (drapes de feuilles sur les bords)
                        if (y == 0 && dist >= layerRadius - 1.5D && random.nextFloat() < this.droopChance) {
                            int len = 1 + random.nextInt(this.droopLength);
                            for (int d = 1; d <= len; d++) {
                                tryPlaceLeaf(level, blockSetter, random, config, pos.below(d));
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public int foliageHeight(RandomSource random, int height, TreeConfiguration config) {
        return 3;
    }

    @Override
    protected boolean shouldSkipLocation(RandomSource random, int localX, int localY, int localZ, int range, boolean large) {
        return false;
    }
}