package fr.marthym.worldgen.trees.foliage;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fr.marthym.worldgen.trees.ModTreePlacers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;

import java.util.List;

public class CloudFoliagePlacer extends FoliagePlacer {
    public static final MapCodec<CloudFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    IntProvider.codec(0, 16).fieldOf("radius").forGetter(p -> p.radius),
                    IntProvider.codec(0, 16).fieldOf("offset").forGetter(p -> p.offset),
                    Codec.floatRange(1.0F, 8.0F).optionalFieldOf("crown_height", 2.5F).forGetter(p -> p.crownHeight),
                    Codec.floatRange(1.0F, 8.0F).optionalFieldOf("crown_depth", 3.0F).forGetter(p -> p.crownDepth),
                    Codec.floatRange(0.0F, 0.8F).optionalFieldOf("irregularity", 0.28F).forGetter(p -> p.irregularity),
                    Codec.floatRange(0.2F, 1.0F).optionalFieldOf("density", 0.88F).forGetter(p -> p.density),
                    Codec.intRange(0, 8).optionalFieldOf("satellite_count", 3).forGetter(p -> p.satelliteCount),
                    Codec.intRange(0, 24).optionalFieldOf("fruit_count", 5).forGetter(p -> p.fruitCount),
                    Codec.STRING.optionalFieldOf("fruit_block", "minecraft:air").forGetter(p -> p.fruitBlock)
            ).apply(instance, CloudFoliagePlacer::new)
    );

    private final float crownHeight;
    private final float crownDepth;
    private final float irregularity;
    private final float density;
    private final int satelliteCount;
    private final int fruitCount;
    private final String fruitBlock;

    public CloudFoliagePlacer(
            IntProvider radius,
            IntProvider offset,
            float crownHeight,
            float crownDepth,
            float irregularity,
            float density,
            int satelliteCount,
            int fruitCount,
            String fruitBlock
    ) {
        super(radius, offset);
        this.crownHeight = crownHeight;
        this.crownDepth = crownDepth;
        this.irregularity = irregularity;
        this.density = density;
        this.satelliteCount = satelliteCount;
        this.fruitCount = fruitCount;
        this.fruitBlock = fruitBlock;
    }

    @Override
    protected FoliagePlacerType<?> type() {
        return ModTreePlacers.CLOUD_FOLIAGE_PLACER;
    }

    @Override
    protected void createFoliage(
            LevelSimulatedReader level,
            FoliageSetter setter,
            RandomSource random,
            TreeConfiguration config,
            int maxFreeTreeHeight,
            FoliageAttachment attachment,
            int foliageHeight,
            int foliageRadius,
            int offset
    ) {
        BlockPos center = attachment.pos().above(offset);
        int lobeRole = Mth.clamp(attachment.radiusOffset() + 1, 0, 2);
        int baseRadius = Mth.clamp(foliageRadius, 2, 12);

        double rxBase = baseRadius * (lobeRole == 2 ? 0.82D : (lobeRole == 0 ? 1.12D : 1.02D));
        double ryBase = this.crownHeight * (lobeRole == 2 ? 1.18D : 0.86D);
        double rzBase = this.crownDepth * (lobeRole == 0 ? 0.94D : 1.04D);

        int fruitTarget = this.fruitCount / 3 + (lobeRole < this.fruitCount % 3 ? 1 : 0);

        List<BlockPos> fruitCandidates = Lists.newArrayList();
        List<double[]> cloudParts = Lists.newArrayList();

        cloudParts.add(new double[]{
                center.getX(),
                center.getY() + (lobeRole == 2 ? 1 : 0),
                center.getZ(),
                rxBase,
                ryBase,
                rzBase
        });

        for (int sat = 0; sat < this.satelliteCount; sat++) {
            double angle = random.nextDouble() * Math.PI * 2.0D;
            double distance = baseRadius * (0.48D + random.nextDouble() * 0.28D);
            cloudParts.add(new double[]{
                    center.getX() + Math.round(Math.cos(angle) * distance),
                    center.getY() + Math.round((random.nextDouble() - 0.5D) * ryBase * 0.85D),
                    center.getZ() + Math.round(Math.sin(angle) * distance),
                    rxBase * (0.34D + random.nextDouble() * 0.16D),
                    ryBase * (0.42D + random.nextDouble() * 0.20D),
                    rzBase * (0.34D + random.nextDouble() * 0.16D)
            });
        }

        for (double[] part : cloudParts) {
            int ix = Mth.ceil(part[3]);
            int iy = Mth.ceil(part[4]);
            int iz = Mth.ceil(part[5]);
            for (int dx = -ix; dx <= ix; dx++) {
                for (int dy = -iy; dy <= iy; dy++) {
                    for (int dz = -iz; dz <= iz; dz++) {
                        double norm = (dx * dx) / (part[3] * part[3])
                                + (dy * dy) / (part[4] * part[4])
                                + (dz * dz) / (part[5] * part[5]);
                        double edge = 1.0D + (random.nextDouble() - 0.5D) * this.irregularity;
                        if (norm > edge || random.nextDouble() > this.density) {
                            continue;
                        }
                        BlockPos leafPos = new BlockPos((int) part[0] + dx, (int) part[1] + dy, (int) part[2] + dz);
                        if (tryPlaceLeaf(level, setter, random, config, leafPos) && norm > 0.68D && random.nextDouble() < 0.23D) {
                            int ax = Math.abs(dx);
                            int ay = Math.abs(dy);
                            int az = Math.abs(dz);
                            BlockPos fruitPos;
                            if (ax >= ay && ax >= az) {
                                fruitPos = leafPos.offset(dx >= 0 ? 1 : -1, 0, 0);
                            } else if (ay >= ax && ay >= az) {
                                fruitPos = leafPos.offset(0, dy >= 0 ? 1 : -1, 0);
                            } else {
                                fruitPos = leafPos.offset(0, 0, dz >= 0 ? 1 : -1);
                            }
                            if (!fruitCandidates.contains(fruitPos)) {
                                fruitCandidates.add(fruitPos);
                            }
                        }
                    }
                }
            }
        }

        ResourceLocation fruitId = ResourceLocation.tryParse(this.fruitBlock);
        BlockState fruitState = (fruitId != null
                ? BuiltInRegistries.BLOCK.getOptional(fruitId).orElse(Blocks.AIR)
                : Blocks.AIR
        ).defaultBlockState();

        int placed = 0;
        while (placed < fruitTarget && !fruitCandidates.isEmpty()) {
            BlockPos fruitPos = fruitCandidates.remove(random.nextInt(fruitCandidates.size()));
            if (setStateIfFree(level, setter, fruitPos, fruitState)) {
                placed++;
            }
        }
    }

    private static boolean setStateIfFree(
            LevelSimulatedReader level,
            FoliageSetter setter,
            BlockPos pos,
            BlockState state
    ) {
        if (setter.isSet(pos) || !TreeFeature.validTreePos(level, pos)) {
            return false;
        }
        setter.set(pos, state);
        return true;
    }

    @Override
    public int foliageHeight(RandomSource random, int height, TreeConfiguration config) {
        return 1;
    }

    @Override
    protected boolean shouldSkipLocation(RandomSource random, int localX, int localY, int localZ, int range, boolean large) {
        return false;
    }
}