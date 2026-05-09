package net.bambinio.bambiniomodunleashed.item;

import net.bambinio.bambiniomodunleashed.BambinioModUnleashed;
import net.bambinio.bambiniomodunleashed.item.custom.ChiselItem;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems {

    public static final Item METAL_ROD = registerItem("metal_rod", Item::new);
    public static final Item RUBY = registerItem("ruby", Item::new);
    public static final Item RAW_RUBY = registerItem("raw_ruby", Item::new);
    public static final Item CHISEL = registerItem("chisel", properties -> new ChiselItem(properties.durability(32)));


    private static Item registerItem(String name, Function <Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(BambinioModUnleashed.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BambinioModUnleashed.MOD_ID, name)))));
    }

    public static void registerModItems() {
        BambinioModUnleashed.LOGGER.info("Registering Mod Items For: " + BambinioModUnleashed.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(METAL_ROD);
            output.accept(RUBY);
            output.accept(RAW_RUBY);
            output.accept(CHISEL);
        });
    }

}
