package net.bambinio.bambiniomodunleashed.datagen;
import net.bambinio.bambiniomodunleashed.block.ModBlocks;
import net.bambinio.bambiniomodunleashed.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {
                List<ItemLike> FLUORITE_SMELTABLES = List.of(ModItems.RAW_RUBY, ModBlocks.RUBY_ORE, ModBlocks.RUBY_DEEPSLATE_ORE);

                oreSmelting(FLUORITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.RUBY, 0.25f, 200, "ruby");
                oreBlasting(FLUORITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.RUBY, 0.25f, 100, "ruby");

                nineBlockStorageRecipes(RecipeCategory.MISC, ModItems.RUBY, RecipeCategory.BUILDING_BLOCKS, ModBlocks.RUBY_BLOCK);

                shaped(RecipeCategory.MISC, ModBlocks.RAW_RUBY_BLOCK)
                        .pattern("RRR")
                        .pattern("RRR")
                        .pattern("RRR")
                        .define('R', ModItems.RAW_RUBY)
                        .unlockedBy(getHasName(ModItems.RAW_RUBY), has(ModItems.RAW_RUBY))
                        .group("ruby")
                        .save(output);

                shaped(RecipeCategory.MISC, ModItems.CHISEL)
                        .pattern(" D ")
                        .pattern("DBD")
                        .pattern(" M ")
                        .define('M', ModItems.METAL_ROD)
                        .define('B', Items.BRUSH)
                        .define('D', Items.IRON_INGOT)
                        .unlockedBy(getHasName(Items.BRUSH), has(Items.BRUSH))
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .group("brush")
                        .save(output);

                shaped(RecipeCategory.MISC, ModItems.METAL_ROD)
                        .pattern(" i ")
                        .pattern("iSi")
                        .pattern(" i ")
                        .define('S', Items.STICK)
                        .define('i', Items.IRON_NUGGET)
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .group("stick")
                        .save(output);

                shapeless(RecipeCategory.MISC, ModItems.RAW_RUBY, 9)
                        .requires(ModBlocks.RAW_RUBY_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.RAW_RUBY_BLOCK), has(ModBlocks.RAW_RUBY_BLOCK))
                        .group("ruby")
                        .save(output);

                shapeless(RecipeCategory.MISC, ModItems.RAW_RUBY, 4)
                        .requires(ModItems.RUBY)
                        .requires(Items.STICK)
                        .unlockedBy(getHasName(ModItems.RUBY), has(ModItems.RUBY))
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .group("ruby")
                        .save(output, "raw_ruby_from_ruby_and_stick");

            }
        };
    }

    @Override
    public String getName() {
        return "Bambinio Very Special Recipes >:)";
    }
}