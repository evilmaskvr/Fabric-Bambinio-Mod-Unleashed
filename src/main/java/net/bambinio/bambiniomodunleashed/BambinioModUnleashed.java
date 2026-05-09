package net.bambinio.bambiniomodunleashed;

import net.bambinio.bambiniomodunleashed.block.ModBlocks;
import net.bambinio.bambiniomodunleashed.creativemodetab.ModCreativeModeTabs;
import net.bambinio.bambiniomodunleashed.item.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BambinioModUnleashed implements ModInitializer {

	public static final String MOD_ID = "bambiniomodunleashed";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModCreativeModeTabs.registerModCreativeModeTabs();
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
	}
}