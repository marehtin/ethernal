package fr.marthym;

import fr.marthym.blocks.ModBlocks;
import fr.marthym.items.ModItemGroups;
import fr.marthym.items.ModItems;
import net.fabricmc.api.ModInitializer;
import net.lcc.sollib.api.common.logger.SolLogger;
import net.lcc.sollib.api.common.registry.SolModContainer;

public class Ethernal implements ModInitializer {
	public static final String MOD_ID = "ethernal";
	public static final SolModContainer MOD = new SolModContainer("Ethernal", MOD_ID);

	public static final SolLogger LOGGER = MOD.getLogger();

	@Override
	public void onInitialize() {
		LOGGER.info("Welcome to Ethernal.");
		ModItems.register();
		ModBlocks.register();
		ModItemGroups.register();
	}

}
