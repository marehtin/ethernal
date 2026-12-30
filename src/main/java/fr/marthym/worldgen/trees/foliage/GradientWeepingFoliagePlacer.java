package fr.marthym.worldgen.trees.foliage;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fr.marthym.worldgen.trees.ModTreePlacers;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public class GradientWeepingFoliagePlacer extends FoliagePlacer {
    public static final MapCodec<GradientWeepingFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec(instance ->
            foliagePlacerParts(instance).and(instance.group(
                    Codec.intRange(1, 8).fieldOf("droop_length").forGetter(p -> p.droopLength),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("droop_chance").forGetter(p -> p.droopChance),
                    BlockStateProvider.CODEC.fieldOf("top_foliage_provider").forGetter(p -> p.topFoliageProvider),
                    BlockStateProvider.CODEC.fieldOf("mid_foliage_provider").forGetter(p -> p.midFoliageProvider),
                    BlockStateProvider.CODEC.fieldOf("tip_foliage_provider").forGetter(p -> p.tipFoliageProvider)
            )).apply(instance, GradientWeepingFoliagePlacer::new)
    );

    private final int droopLength;
    private final float droopChance;
    private final BlockStateProvider topFoliageProvider;
    private final BlockStateProvider midFoliageProvider;
    private final BlockStateProvider tipFoliageProvider;

    public GradientWeepingFoliagePlacer(
            IntProvider radius,
            IntProvider offset,
            int droopLength,
            float droopChance,
            BlockStateProvider topFoliageProvider,
            BlockStateProvider midFoliageProvider,
            BlockStateProvider tipFoliageProvider
    ) {
        super(radius, offset);
        this.droopLength = droopLength;
        this.droopChance = droopChance;
        this.topFoliageProvider = topFoliageProvider;
        this.midFoliageProvider = midFoliageProvider;
        this.tipFoliageProvider = tipFoliageProvider;
    }

    @Override
    protected FoliagePlacerType<?> type() {
        return ModTreePlacers.GRADIENT_WEEPING_FOLIAGE_PLACER;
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

        for (int y = 2; y >= -1; y--) {
            int layerRadius = y == 2 ? radius - 2 : (y == 1 ? radius - 1 : radius);
            if (layerRadius < 1) continue;

            float layerT = switch (y) {
                case 2 -> 0.00F;  // Jaune
                case 1 -> 0.22F;  // Jaune -> légère transition Orange
                case 0 -> 0.50F;  // Orange
                default -> 0.68F; // Orange -> Rose
            };

            for (int x = -layerRadius; x <= layerRadius; x++) {
                for (int z = -layerRadius; z <= layerRadius; z++) {
                    double dist = Math.sqrt(x * x + z * z);
                    if (dist <= layerRadius + (random.nextFloat() * 0.6F - 0.3F)) {
                        BlockPos pos = center.offset(x, y, z);
                        placeGradientLeaf(level, blockSetter, random, pos, layerT);

                        // Chutes pleureuses sous la couche basse (y = -1) sans écraser le dôme
                        if (y == -1 && dist >= layerRadius - 1.5D && random.nextFloat() < this.droopChance) {
                            int len = 1 + random.nextInt(this.droopLength);
                            for (int d = 1; d <= len; d++) {
                                float droopT = 0.72F + ((float) d / (float) len) * 0.28F;
                                placeGradientLeaf(level, blockSetter, random, pos.below(d), droopT);
                            }
                        }
                    }
                }
            }
        }
    }

    private void placeGradientLeaf(
            LevelSimulatedReader level,
            FoliageSetter setter,
            RandomSource random,
            BlockPos pos,
            float t
    ) {
        if (!TreeFeature.validTreePos(level, pos)) return;

        // Bruit de ±0.14 pour fondre les transitions entre les 3 bandes
        float noisyT = t + (random.nextFloat() - 0.5F) * 0.28F;

        BlockState state;
        if (noisyT < 0.45F) {
            state = this.topFoliageProvider.getState(random, pos); // Yellow
        } else if (noisyT < 0.75F) {
            state = this.midFoliageProvider.getState(random, pos); // Orange
        } else {
            state = this.tipFoliageProvider.getState(random, pos); // Rose
        }

        setter.set(pos, state);
    }

    @Override
    public int foliageHeight(RandomSource random, int height, TreeConfiguration config) {
        return 4;
    }

    @Override
    protected boolean shouldSkipLocation(RandomSource random, int localX, int localY, int localZ, int range, boolean large) {
        return false;
    }
}