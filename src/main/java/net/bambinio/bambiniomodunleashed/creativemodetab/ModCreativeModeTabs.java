package net.bambinio.bambiniomodunleashed.creativemodetab;

import net.bambinio.bambiniomodunleashed.BambinioModUnleashed;
import net.bambinio.bambiniomodunleashed.block.ModBlocks;
import net.bambinio.bambiniomodunleashed.item.ModItems;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTabs {
    public static final CreativeModeTab FLUORITE_ITEM_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(BambinioModUnleashed.MOD_ID, "ruby_items"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.RUBY))
                    .title(Component.translatable("creativemodetab.bambiniomodunleashed.ruby_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.RUBY);
                        output.accept(ModItems.RAW_RUBY);
                        output.accept(ModItems.CHISEL);

                    }).build());

    public static final CreativeModeTab FLUORITE_BLOCK_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(BambinioModUnleashed.MOD_ID, "ruby_blocks"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.RUBY_BLOCK))
                    .title(Component.translatable("creativemodetab.bambiniomodunleashed.ruby_blocks"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.RUBY_BLOCK);
                        output.accept(ModBlocks.RAW_RUBY_BLOCK);
                        output.accept(ModBlocks.RUBY_DEEPSLATE_ORE);
                        output.accept(ModBlocks.RUBY_ORE);


                    }).build());

    public static final CreativeModeTab CUSTOM_ITEMS = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(BambinioModUnleashed.MOD_ID, "custom_items"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.CHISEL))
                    .title(Component.translatable("creativemodetab.bambiniomodunleashed.custom_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.CHISEL);


                    }).build());


    public static void registerModCreativeModeTabs() {
        BambinioModUnleashed.LOGGER.info("Registering Creative Mode Tabs for " + BambinioModUnleashed.MOD_ID);
    }
}
