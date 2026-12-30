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
import java.util.Optional;
import java.util.function.BiConsumer;

public class BifurcatedTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<BifurcatedTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Codec.intRange(0, 32).fieldOf("base_height").forGetter(p -> p.baseHeight),
                    Codec.intRange(0, 24).fieldOf("height_rand_a").forGetter(p -> p.heightRandA),
                    Codec.intRange(0, 24).fieldOf("height_rand_b").forGetter(p -> p.heightRandB),
                    Codec.intRange(0, 2).optionalFieldOf("trunk_thickness", 0).forGetter(p -> p.trunkThickness),
                    Codec.intRange(3, 64).optionalFieldOf("lower_branch_height").forGetter(p -> p.lowerBranchHeight),
                    Codec.intRange(3, 64).optionalFieldOf("upper_branch_height").forGetter(p -> p.upperBranchHeight),
                    Codec.intRange(2, 16).optionalFieldOf("branch_length", 5).forGetter(p -> p.branchLength),
                    Codec.intRange(0, 4).optionalFieldOf("branch_rise", 1).forGetter(p -> p.branchRise),
                    Codec.floatRange(0.0F, 90.0F).optionalFieldOf("branch_angle_variation", 35.0F).forGetter(p -> p.branchAngleVariation)
            ).apply(instance, BifurcatedTrunkPlacer::new)
    );
    private final int trunkThickness;
    private final Optional<Integer> lowerBranchHeight;
    private final Optional<Integer> upperBranchHeight;
    private final int branchLength;
    private final int branchRise;
    private final float branchAngleVariation;

    public BifurcatedTrunkPlacer(
            int baseHeight, int heightRandA, int heightRandB,
            int trunkThickness,
            Optional<Integer> lowerBranchHeight,
            Optional<Integer> upperBranchHeight,
            int branchLength,
            int branchRise,
            float branchAngleVariation
    ) {
        super(baseHeight, heightRandA, heightRandB);
        this.trunkThickness = trunkThickness;
        this.lowerBranchHeight = lowerBranchHeight;
        this.upperBranchHeight = upperBranchHeight;
        this.branchLength = branchLength;
        this.branchRise = branchRise;
        this.branchAngleVariation = branchAngleVariation;
    }

    @Override
    protected TrunkPlacerType<?> type() {
        return ModTreePlacers.BIFURCATED_TRUNK_PLACER;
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
            placeBarkBlock(level, blockSetter, random, startPos.above(y), config, Direction.Axis.Y);
            for (int r = 1; r <= this.trunkThickness; r++) {
                placeBarkBlock(level, blockSetter, random, startPos.offset(r, y, 0), config, Direction.Axis.Y);
                placeBarkBlock(level, blockSetter, random, startPos.offset(-r, y, 0), config, Direction.Axis.Y);
                placeBarkBlock(level, blockSetter, random, startPos.offset(0, y, r), config, Direction.Axis.Y);
                placeBarkBlock(level, blockSetter, random, startPos.offset(0, y, -r), config, Direction.Axis.Y);
            }
        }

        int defaultLowerY = (int) Math.round(height * 0.46D);
        int lowerY = Mth.clamp(
                this.lowerBranchHeight.orElse(defaultLowerY),
                3,
                Math.max(3, height - 4)
        );
        int defaultUpperY = (int) Math.round(height * 0.72D);
        int upperY = Mth.clamp(
                this.upperBranchHeight.orElse(defaultUpperY),
                lowerY + 2,
                Math.max(lowerY + 2, height - 2)
        );

        double angleSpread = Math.toRadians(Mth.clamp(this.branchAngleVariation, 0.0F, 90.0F));
        double lowerAngle = random.nextDouble() * Math.PI * 2.0D;
        double upperAngle = lowerAngle + Math.PI + (random.nextDouble() * 2.0D - 1.0D) * angleSpread;

        int lowerLen = Math.max(2, (int) Math.round(this.branchLength * (0.88D + random.nextDouble() * 0.24D)));
        int upperLen = Math.max(2, (int) Math.round(this.branchLength * (0.88D + random.nextDouble() * 0.24D)));

        BlockPos lowerStart = startPos.above(lowerY);
        BlockPos lowerEnd = lowerStart.offset(
                (int) Math.round(Math.cos(lowerAngle) * lowerLen),
                this.branchRise,
                (int) Math.round(Math.sin(lowerAngle) * lowerLen)
        );

        BlockPos upperStart = startPos.above(upperY);
        BlockPos upperEnd = upperStart.offset(
                (int) Math.round(Math.cos(upperAngle) * upperLen),
                this.branchRise,
                (int) Math.round(Math.sin(upperAngle) * upperLen)
        );

        drawOrthoPath(level, blockSetter, random, config, lowerStart, lowerEnd);
        drawOrthoPath(level, blockSetter, random, config, upperStart, upperEnd);

        foliageAttachments.add(new FoliagePlacer.FoliageAttachment(lowerEnd, -1, false));
        foliageAttachments.add(new FoliagePlacer.FoliageAttachment(upperEnd, 0, false));
        foliageAttachments.add(new FoliagePlacer.FoliageAttachment(startPos.above(height - 1), 1, false));

        return foliageAttachments;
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