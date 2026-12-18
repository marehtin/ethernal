package fr.marthym.blocks;

import fr.marthym.Ethernal;
import net.lcc.sollib.api.common.registry.data.block.BlockModel;
import net.lcc.sollib.api.common.registry.holder.BlockHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class ModBlocks {

    public static void register() {
    }

    public static final BlockHolder ETHERNIUM_ORE =
            Ethernal.MOD.register(BlockHolder.class, "ethernium_ore", () -> new Block(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
    )).withItem().withModel(BlockModel.CUBE);
    public static final BlockHolder DEEPSLATE_ETHERNIUM_ORE =
            Ethernal.MOD.register(BlockHolder.class, "deepslate_ethernium_ore", () -> new Block(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
    )).withItem().withModel(BlockModel.CUBE);
}
