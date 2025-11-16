package jaiz.crazyfarming;

import jaiz.crazyfarming.block.ModBlocks;
import jaiz.crazyfarming.item.ModItemGroups;
import jaiz.crazyfarming.item.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CrazyFarming implements ModInitializer {
	public static final String MOD_ID = "crazyfarming";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModBlocks.registerModBlocks();
		ModItems.registerModItems();
		ModItemGroups.registerItemGroups();

		LOGGER.info("Time to farm lowkey crazy style");
	}
}