package net.bambinio.bambiniomodunleashed;

import net.bambinio.bambiniomodunleashed.datagen.ModBlockLootTableProvider;
import net.bambinio.bambiniomodunleashed.datagen.ModBlockTagsProvider;
import net.bambinio.bambiniomodunleashed.datagen.ModModelProvider;
import net.bambinio.bambiniomodunleashed.datagen.ModRecipeProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class BambinioModUnleashedDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModBlockTagsProvider::new);
		pack.addProvider(ModBlockLootTableProvider::new);
		pack.addProvider(ModRecipeProvider::new);
	}
}
