package fr.marthym;

import com.terraformersmc.terraform.boat.api.client.TerraformBoatClientHelper;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.resources.ResourceLocation; // ou ton Identifier SolLib si compatible

public class EthernalClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        TerraformBoatClientHelper.registerModelLayers(
                ResourceLocation.fromNamespaceAndPath(Ethernal.MOD_ID, "luminous"),
                false
        );
    }
}