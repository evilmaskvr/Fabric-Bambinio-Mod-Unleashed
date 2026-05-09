package net.bambinio.bambiniomodunleashed.block;

import net.bambinio.bambiniomodunleashed.BambinioModUnleashed;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class ModBlocks {

    public static final Block RUBY_ORE = registerBlock("ruby_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5),
                    properties.strength(3f).requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block RUBY_DEEPSLATE_ORE = registerBlock("ruby_deepslate_ore",
            properties -> new DropExperienceBlock(UniformInt.of(3, 6),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));

    public static final Block RAW_RUBY_BLOCK = registerBlock("raw_ruby_block",
            properties -> new DropExperienceBlock(UniformInt.of(0, 0),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.IRON)));

    public static final Block RUBY_BLOCK = registerBlock("ruby_block",
            properties -> new DropExperienceBlock(UniformInt.of(0, 0),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.IRON)));

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BambinioModUnleashed.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(BambinioModUnleashed.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(BambinioModUnleashed.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BambinioModUnleashed.MOD_ID, name)))));
    }

    public static void registerModBlocks() {
        BambinioModUnleashed.LOGGER.info("Registering Mod Blocks for " + BambinioModUnleashed.MOD_ID);
    }
}