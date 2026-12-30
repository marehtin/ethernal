package fr.marthym;

import com.terraformersmc.terraform.boat.api.client.TerraformBoatClientHelper;
import fr.marthym.blocks.ModBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation; // ou ton Identifier SolLib si compatible


public class EthernalClient implements ClientModInitializer {
    public static final int DEFAULT_REHTE_FOLIAGE_COLOR = 0xa36234;
    public static final int DEFAULT_REHTE_GRASS_COLOR = 0x4aab6a;

    @Override
    public void onInitializeClient() {
        Ethernal.LOGGER.info("Ethernal Client initializing.");
        TerraformBoatClientHelper.registerModelLayers(
                ResourceLocation.fromNamespaceAndPath(Ethernal.MOD_ID, "luminous"), false
        );
        TerraformBoatClientHelper.registerModelLayers(
                ResourceLocation.fromNamespaceAndPath(Ethernal.MOD_ID, "beryl"), false
        );
        TerraformBoatClientHelper.registerModelLayers(
                ResourceLocation.fromNamespaceAndPath(Ethernal.MOD_ID, "ulustra"), false
        );

        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ROSE_LUMINOUS_LEAVES.get(), RenderType.cutoutMipped());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ORANGE_LUMINOUS_LEAVES.get(), RenderType.cutoutMipped());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.YELLOW_LUMINOUS_LEAVES.get(), RenderType.cutoutMipped());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.BERYL_LEAVES.get(), RenderType.cutoutMipped());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ULUSTRA_LEAVES.get(), RenderType.cutoutMipped());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.BLIGHTED_GRASS_BLOCK.get(), RenderType.cutoutMipped());

        ColorProviderRegistry.BLOCK.register((state, level, pos, tintIndex) -> {
            if (tintIndex != 0) return -1;
            if (level != null && pos != null) {
                return BiomeColors.getAverageFoliageColor(level, pos);
            }
            return DEFAULT_REHTE_FOLIAGE_COLOR;
        }, ModBlocks.BERYL_LEAVES.get());
        ColorProviderRegistry.ITEM.register((stack, tintIndex) ->
                        tintIndex == 0 ? DEFAULT_REHTE_FOLIAGE_COLOR : -1,
                ModBlocks.BERYL_LEAVES.get()
        );

        ColorProviderRegistry.BLOCK.register((state, level, pos, tintIndex) -> {
            if (tintIndex != 0) return -1;
            return (level != null && pos != null)
                    ? BiomeColors.getAverageGrassColor(level, pos)
                    : DEFAULT_REHTE_GRASS_COLOR;
        }, ModBlocks.BLIGHTED_GRASS_BLOCK.get());

        ColorProviderRegistry.ITEM.register((stack, tintIndex) ->
                        tintIndex == 0 ? DEFAULT_REHTE_GRASS_COLOR : -1,
                ModBlocks.BLIGHTED_GRASS_BLOCK.get()
        );
    }
}