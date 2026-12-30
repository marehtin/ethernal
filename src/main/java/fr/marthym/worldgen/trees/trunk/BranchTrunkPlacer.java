package fr.marthym.worldgen.trees.trunk;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fr.marthym.worldgen.trees.ModTreePlacers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

import java.util.List;
import java.util.function.BiConsumer;

public class BranchTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<BranchTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Codec.intRange(0, 32).fieldOf("base_height").forGetter(p -> p.baseHeight),
                    Codec.intRange(0, 24).fieldOf("height_rand_a").forGetter(p -> p.heightRandA),
                    Codec.intRange(0, 24).fieldOf("height_rand_b").forGetter(p -> p.heightRandB),
                    Codec.floatRange(1.0F, 4.0F).optionalFieldOf("base_radius", 2.2F).forGetter(p -> p.baseRadius),
                    Codec.intRange(4, 24).optionalFieldOf("branch_count", 13).forGetter(p -> p.branchCount),
                    Codec.intRange(2, 10).optionalFieldOf("branch_levels", 5).forGetter(p -> p.branchLevels)
            ).apply(instance, BranchTrunkPlacer::new)
    );

    private final float baseRadius;
    private final int branchCount;
    private final int branchLevels;

    public BranchTrunkPlacer(
            int baseHeight,
            int heightRandA,
            int heightRandB,
            float baseRadius,
            int branchCount,
            int branchLevels
    ) {
        super(baseHeight, heightRandA, heightRandB);
        this.baseRadius = baseRadius;
        this.branchCount = branchCount;
        this.branchLevels = branchLevels;
    }

    @Override
    protected TrunkPlacerType<?> type() {
        return ModTreePlacers.BRANCH_TRUNK_PLACER;
    }

    @Override
    public List<FoliagePlacer.FoliageAttachment> placeTrunk(
            LevelSimulatedReader level,
            BiConsumer<BlockPos, BlockState> blockSetter,
            RandomSource random,
            int freeTreeHeight,
            BlockPos startPos,
            TreeConfiguration config
    ) {
        int height = Math.max(5, freeTreeHeight);
        List<FoliagePlacer.FoliageAttachment> foliageAttachments = Lists.newArrayList();

        setDirtAt(level, blockSetter, random, startPos.below(), config);

        for (int y = 0; y < height; y++) {
            double r = Math.max(0.6D, this.baseRadius * (1.0D - (y / (double) height) * 0.65D));
            placeDiscLogs(level, blockSetter, random, config, startPos.above(y), r);
        }

        int minY = (int) Math.floor(height * 0.42D);
        int step = Math.max(1, (int) Math.floor((height * 0.52D) / this.branchLevels));

        for (int i = 0; i < this.branchCount; i++) {
            double angle = (i / (double) this.branchCount) * Math.PI * 2.0D + (random.nextDouble() - 0.5D) * 0.3D;
            int by = Mth.clamp(minY + (i % this.branchLevels) * step, 4, height - 1);
            double len = 3.5D + random.nextDouble() * 2.5D;

            BlockPos start = startPos.above(by);
            BlockPos end = startPos.offset(
                    (int) Math.round(Math.cos(angle) * len),
                    by + 1 + (int) Math.round(random.nextDouble() * 2.0D),
                    (int) Math.round(Math.sin(angle) * len)
            );

            drawOrthoPath(level, blockSetter, random, config, start, end);
            foliageAttachments.add(new FoliagePlacer.FoliageAttachment(end, 0, false));
        }

        foliageAttachments.add(new FoliagePlacer.FoliageAttachment(startPos.above(height), 0, false));
        return foliageAttachments;
    }

    private void placeDiscLogs(
            LevelSimulatedReader level,
            BiConsumer<BlockPos, BlockState> blockSetter,
            RandomSource random,
            TreeConfiguration config,
            BlockPos center,
            double radius
    ) {
        int ceilR = Mth.ceil(radius);
        double rSq = radius * radius;
        for (int x = -ceilR; x <= ceilR; x++) {
            for (int z = -ceilR; z <= ceilR; z++) {
                if (x * x + z * z <= rSq) {
                    placeBarkBlock(level, blockSetter, random, center.offset(x, 0, z), config, Direction.Axis.Y);
                }
            }
        }
    }

    private void drawOrthoPath(
            LevelSimulatedReader level,
            BiConsumer<BlockPos, BlockState> blockSetter,
            RandomSource random,
            TreeConfiguration config,
            BlockPos start,
            BlockPos end
    ) {
        int x = start.getX();
        int y = start.getY();
        int z = start.getZ();

        int dx = end.getX() - x;
        int dy = end.getY() - y;
        int dz = end.getZ() - z;

        int sx = Integer.signum(dx);
        int sy = Integer.signum(dy);
        int sz = Integer.signum(dz);

        int ax = Math.abs(dx);
        int ay = Math.abs(dy);
        int az = Math.abs(dz);

        int totalSteps = ax + ay + az;
        if (totalSteps == 0) {
            placeBarkBlock(level, blockSetter, random, start, config, Direction.Axis.Y);
            return;
        }

        int cx = 0;
        int cy = 0;
        int cz = 0;

        for (int i = 0; i < totalSteps; i++) {
            double rx = ax == 0 ? Double.MAX_VALUE : (cx + 0.5D) / ax;
            double ry = ay == 0 ? Double.MAX_VALUE : (cy + 0.5D) / ay;
            double rz = az == 0 ? Double.MAX_VALUE : (cz + 0.5D) / az;

            Direction.Axis axis;
            if (rx <= ry && rx <= rz) {
                x += sx;
                cx++;
                axis = Direction.Axis.X;
            } else if (rz <= ry) {
                z += sz;
                cz++;
                axis = Direction.Axis.Z;
            } else {
                y += sy;
                cy++;
                axis = Direction.Axis.Y;
            }

            placeBarkBlock(level, blockSetter, random, new BlockPos(x, y, z), config, axis);
        }
    }

    private void placeBarkBlock(
            LevelSimulatedReader level,
            BiConsumer<BlockPos, BlockState> blockSetter,
            RandomSource random,
            BlockPos pos,
            TreeConfiguration config,
            Direction.Axis axis
    ) {
        if (this.validTreePos(level, pos)) {
            BlockState state = config.trunkProvider.getState(random, pos);
            if (state.hasProperty(RotatedPillarBlock.AXIS)) {
                state = state.setValue(RotatedPillarBlock.AXIS, axis);
            }
            blockSetter.accept(pos, state);
        }
    }
}