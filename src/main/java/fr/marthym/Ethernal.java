package fr.marthym;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.ResourceLocation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Ethernal implements ModInitializer {
	public static final String MOD_ID = "ethernal";
	public static final SolModContainer MOD = new SolModContainer("Ethernal", MOD_ID);

	public static final Logger LOGGER = MOD.getLogger();

	@Override
	public void onInitialize() {
		LOGGER.info("Welcome to Ethernal.");
	}

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
