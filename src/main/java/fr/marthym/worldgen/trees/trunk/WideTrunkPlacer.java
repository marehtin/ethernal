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
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

import java.util.List;
import java.util.function.BiConsumer;

public class WideTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<WideTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(instance ->
            trunkPlacerParts(instance).and(instance.group(
                    Codec.floatRange(1.0F, 4.0F).fieldOf("base_radius").forGetter(p -> p.baseRadius),
                    Codec.intRange(3, 20).fieldOf("branch_count").forGetter(p -> p.branchCount),
                    Codec.intRange(1, 6).fieldOf("branch_levels").forGetter(p -> p.branchLevels),
                    BlockStateProvider.CODEC.fieldOf("secondary_bark_provider").forGetter(p -> p.secondaryBarkProvider),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("secondary_bark_chance").forGetter(p -> p.secondaryBarkChance)
            )).apply(instance, WideTrunkPlacer::new)
    );

    private final float baseRadius;
    private final int branchCount;
    private final int branchLevels;
    private final BlockStateProvider secondaryBarkProvider;
    private final float secondaryBarkChance;

    public WideTrunkPlacer(
            int baseHeight, int heightRandA, int heightRandB,
            float baseRadius, int branchCount, int branchLevels,
            BlockStateProvider secondaryBarkProvider, float secondaryBarkChance
    ) {
        super(baseHeight, heightRandA, heightRandB);
        this.baseRadius = baseRadius;
        this.branchCount = branchCount;
        this.branchLevels = branchLevels;
        this.secondaryBarkProvider = secondaryBarkProvider;
        this.secondaryBarkChance = secondaryBarkChance;
    }

    @Override
    protected TrunkPlacerType<?> type() {
        return ModTreePlacers.WIDE_TRUNK_PLACER;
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
        List<FoliagePlacer.FoliageAttachment> foliageAttachments = Lists.newArrayList();

        // tronc
        BlockPos.MutableBlockPos mutablePos = new BlockPos.MutableBlockPos();
        for (int y = 0; y < freeTreeHeight; y++) {
            float progress = (float) y / (float) freeTreeHeight;
            // Le rayon diminue progressivement avec la hauteur
            float currentRadius = this.baseRadius * (1.0F - progress * 0.65F);
            if (y < 3) {
                currentRadius += (3 - y) * 0.35F; // racines
            }

            int ceilRadius = Mth.ceil(currentRadius);
            for (int x = -ceilRadius; x <= ceilRadius; x++) {
                for (int z = -ceilRadius; z <= ceilRadius; z++) {
                    double distSq = x * x + z * z;
                    if (distSq <= currentRadius * currentRadius) {
                        mutablePos.setWithOffset(startPos, x, y, z);
                        placeBarkBlock(level, blockSetter, random, mutablePos, config, Direction.Axis.Y);
                    }
                }
            }
        }

        // branches
        int branchStartY = Math.max(4, (int) (freeTreeHeight * 0.35F));
        float angleStep = (float) (Math.PI * 2.0D / this.branchCount);

        for (int i = 0; i < this.branchCount; i++) {
            float angle = i * angleStep + (random.nextFloat() - 0.5F) * 0.45F;
            int yOffset = branchStartY + random.nextInt(Math.max(1, freeTreeHeight - branchStartY));
            BlockPos branchOrigin = startPos.above(yOffset);
            float heightFactor = 1.0F - ((float) (yOffset - branchStartY) / (float) Math.max(1, freeTreeHeight - branchStartY));
            double length = 6.0D + heightFactor * 10.0D + random.nextDouble() * 3.0D;
            double pitch = 0.25D + random.nextDouble() * 0.35D; // Légèrement montantes

            growBranchRecursive(
                    level, blockSetter, random, config,
                    branchOrigin, angle, pitch, length,
                    Math.max(1, this.branchLevels),
                    foliageAttachments
            );
        }
        foliageAttachments.add(new FoliagePlacer.FoliageAttachment(startPos.above(freeTreeHeight), 2, false));

        return foliageAttachments;
    }

    private void growBranchRecursive(
            LevelSimulatedReader level,
            BiConsumer<BlockPos, BlockState> blockSetter,
            RandomSource random,
            TreeConfiguration config,
            BlockPos origin,
            double yaw,
            double pitch,
            double length,
            int levelRemaining,
            List<FoliagePlacer.FoliageAttachment> attachments
    ) {
        double x = origin.getX();
        double y = origin.getY();
        double z = origin.getZ();

        int steps = Mth.ceil(length);
        double dx = Math.cos(yaw) * Math.cos(pitch);
        double dy = Math.sin(pitch);
        double dz = Math.sin(yaw) * Math.cos(pitch);

        BlockPos lastPos = origin;

        for (int s = 0; s < steps; s++) {
            x += dx;
            y += dy;
            z += dz;

            dy -= 0.04D;
            dx += (random.nextDouble() - 0.5D) * 0.08D;
            dz += (random.nextDouble() - 0.5D) * 0.08D;

            BlockPos currentPos = BlockPos.containing(x, y, z);
            if (!currentPos.equals(lastPos)) {
                Direction.Axis axis = Math.abs(dx) > Math.abs(dz) ? Direction.Axis.X : Direction.Axis.Z;
                if (Math.abs(dy) > Math.max(Math.abs(dx), Math.abs(dz))) axis = Direction.Axis.Y;

                placeBarkBlock(level, blockSetter, random, currentPos, config, axis);
                if (levelRemaining >= 3 && s < steps / 2) {
                    placeBarkBlock(level, blockSetter, random, currentPos.below(), config, axis);
                }
                lastPos = currentPos;
            }

            if (levelRemaining > 1 && s > steps / 3 && s < steps - 1 && random.nextFloat() < 0.25F) {
                double newYaw = yaw + (random.nextBoolean() ? 1 : -1) * (0.4D + random.nextDouble() * 0.5D);
                double newPitch = pitch + (random.nextDouble() - 0.3D) * 0.4D;
                growBranchRecursive(
                        level, blockSetter, random, config,
                        currentPos, newYaw, newPitch, length * 0.6D,
                        levelRemaining - 1, attachments
                );
            }
        }

        attachments.add(new FoliagePlacer.FoliageAttachment(lastPos.above(), levelRemaining > 2 ? 1 : 0, false));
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
            BlockStateProvider provider = random.nextFloat() < this.secondaryBarkChance
                    ? this.secondaryBarkProvider
                    : config.trunkProvider;
            BlockState state = provider.getState(random, pos);
            if (state.hasProperty(RotatedPillarBlock.AXIS)) {
                state = state.setValue(RotatedPillarBlock.AXIS, axis);
            }
            blockSetter.accept(pos, state);
        }
    }
}