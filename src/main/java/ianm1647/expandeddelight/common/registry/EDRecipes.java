package ianm1647.expandeddelight.common.registry;

import ianm1647.expandeddelight.ExpandedDelight;
import ianm1647.expandeddelight.common.crafting.JuicerRecipe;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

public final class EDRecipes {
    private EDRecipes() {
    }

    public static final RecipeType<JuicerRecipe> JUICING_TYPE = Registry.register(BuiltInRegistries.RECIPE_TYPE, ExpandedDelight.loc("juicing"),
            new RecipeType<JuicerRecipe>() {
                @Override
                public String toString() {
                    return ExpandedDelight.MODID + ":juicing";
                }
            });
    public static final RecipeSerializer<JuicerRecipe> JUICING_SERIALIZER = Registry.register(BuiltInRegistries.RECIPE_SERIALIZER, ExpandedDelight.loc("juicing"),
            new RecipeSerializer<>(JuicerRecipe.Serializer.codec(), JuicerRecipe.Serializer.streamCodec()));
    // Máy ép không có sổ công thức, nhưng công thức 26.3 bắt buộc có nhóm sổ công thức
    public static final RecipeBookCategory JUICING_BOOK_CATEGORY = Registry.register(BuiltInRegistries.RECIPE_BOOK_CATEGORY, ExpandedDelight.loc("juicing"),
            new RecipeBookCategory());

    public static void init() {
    }
}
