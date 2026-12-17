package ianm1647.expandeddelight.common.registry;

import ianm1647.expandeddelight.ExpandedDelight;
import ianm1647.expandeddelight.common.item.JuicerItem;
import ianm1647.expandeddelight.common.item.LilypadCropItem;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.ClearAllStatusEffectsConsumeEffect;
import net.minecraft.world.level.block.Block;
import vectorwing.farmersdelight.common.FoodValues;
import vectorwing.farmersdelight.common.item.ConsumableItem;
import vectorwing.farmersdelight.common.registry.ModEffects;

public final class EDItems {
    private EDItems() {
    }

    // Thứ tự trong tab sáng tạo
    public static final List<Item> TAB = new ArrayList<>();

    public static final Item CINNAMON_SAPLING = block(EDBlocks.CINNAMON_SAPLING);
    public static final Item CINNAMON_LEAVES = block(EDBlocks.CINNAMON_LEAVES);
    public static final Item CINNAMON_LOG = block(EDBlocks.CINNAMON_LOG);
    public static final Item CINNAMON_WOOD = block(EDBlocks.CINNAMON_WOOD);
    public static final Item CINNAMON_STRIPPED_LOG = block(EDBlocks.CINNAMON_STRIPPED_LOG);
    public static final Item CINNAMON_STRIPPED_WOOD = block(EDBlocks.CINNAMON_STRIPPED_WOOD);
    public static final Item CINNAMON_PLANKS = block(EDBlocks.CINNAMON_PLANKS);
    public static final Item CINNAMON_STAIRS = block(EDBlocks.CINNAMON_STAIRS);
    public static final Item CINNAMON_SLAB = block(EDBlocks.CINNAMON_SLAB);
    public static final Item CINNAMON_FENCE = block(EDBlocks.CINNAMON_FENCE);
    public static final Item CINNAMON_FENCE_GATE = block(EDBlocks.CINNAMON_FENCE_GATE);
    public static final Item CINNAMON_DOOR = block(EDBlocks.CINNAMON_DOOR);
    public static final Item CINNAMON_TRAPDOOR = block(EDBlocks.CINNAMON_TRAPDOOR);
    public static final Item CINNAMON_PRESSURE_PLATE = block(EDBlocks.CINNAMON_PRESSURE_PLATE);
    public static final Item CINNAMON_BUTTON = block(EDBlocks.CINNAMON_BUTTON);
    public static final Item CINNAMON_SIGN = register("cinnamon_sign",
            p -> new StandingAndWallBlockItem(EDBlocks.CINNAMON_SIGN, EDBlocks.CINNAMON_WALL_SIGN, Direction.DOWN, p), new Item.Properties().stacksTo(16).signText());
    public static final Item CINNAMON_HANGING_SIGN = register("cinnamon_hanging_sign",
            p -> new HangingSignItem(EDBlocks.CINNAMON_CEILING_HANGING_SIGN, EDBlocks.CINNAMON_WALL_HANGING_SIGN, p), new Item.Properties().stacksTo(16).signText());
    public static final Item CINNAMON_CABINET = block(EDBlocks.CINNAMON_CABINET);
    public static final Item CINNAMON_BOAT = register("cinnamon_boat", p -> new BoatItem(EDEntityTypes.CINNAMON_BOAT, p), new Item.Properties().stacksTo(1));
    public static final Item CINNAMON_CHEST_BOAT = register("cinnamon_chest_boat", p -> new BoatItem(EDEntityTypes.CINNAMON_CHEST_BOAT, p), new Item.Properties().stacksTo(1));

    public static final Item JUICER = register("juicer", p -> new JuicerItem(EDBlocks.JUICER, p), new Item.Properties().stacksTo(1).useBlockDescriptionPrefix());
    public static final Item CASK = block(EDBlocks.CASK);
    public static final Item MILK_CASK = hiddenBlock(EDBlocks.MILK_CASK);
    public static final Item CHEESE_CASK = hiddenBlock(EDBlocks.CHEESE_CASK);
    public static final Item GOAT_MILK_CASK = hiddenBlock(EDBlocks.GOAT_MILK_CASK);
    public static final Item GOAT_CHEESE_CASK = hiddenBlock(EDBlocks.GOAT_CHEESE_CASK);

    public static final Item ASPARAGUS_CRATE = block(EDBlocks.ASPARAGUS_CRATE);
    public static final Item SWEET_POTATO_CRATE = block(EDBlocks.SWEET_POTATO_CRATE);
    public static final Item CHILI_PEPPER_CRATE = block(EDBlocks.CHILI_PEPPER_CRATE);
    public static final Item CRANBERRY_BAG = block(EDBlocks.CRANBERRY_BAG);

    public static final Item WILD_ASPARAGUS = block(EDBlocks.WILD_ASPARAGUS);
    public static final Item WILD_SWEET_POTATO = block(EDBlocks.WILD_SWEET_POTATO);
    public static final Item WILD_CHILI_PEPPER = block(EDBlocks.WILD_CHILI_PEPPER);
    public static final Item WILD_PEANUTS = block(EDBlocks.WILD_PEANUTS);
    public static final Item CRANBERRY_PLANT = hiddenBlock(EDBlocks.CRANBERRY_PLANT);

    public static final Item SALT_ORE = block(EDBlocks.SALT_ORE);
    public static final Item DEEPSLATE_SALT_ORE = block(EDBlocks.DEEPSLATE_SALT_ORE);

    public static final Item CRUSHING_MALLET = register("crushing_mallet", Item::new, new Item.Properties().durability(64));
    public static final Item GLASS_JAR = register("glass_jar", Item::new, new Item.Properties());
    public static final Item CINNAMON_STICK = register("cinnamon_stick", Item::new, new Item.Properties());
    public static final Item CINNAMON = register("cinnamon", Item::new, new Item.Properties());
    public static final Item SALT_ROCK = register("salt_rock", Item::new, new Item.Properties());
    public static final Item SALT = register("salt", Item::new, new Item.Properties());

    // Sữa dê: Xô xoá mọi hiệu ứng như Xô sữa, Chai xoá 1 hiệu ứng như Chai sữa của Farmer's Delight
    public static final Item GOAT_MILK_BUCKET = register("goat_milk_bucket", p -> new ConsumableItem(p, false),
            new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)
                    .component(DataComponents.CONSUMABLE, Consumables.defaultDrink().onConsume(ClearAllStatusEffectsConsumeEffect.INSTANCE).build()));
    public static final Item GOAT_MILK_BOTTLE = register("goat_milk_bottle", p -> new ConsumableItem(p, false, true),
            new Item.Properties().craftRemainder(Items.GLASS_BOTTLE).stacksTo(16).component(DataComponents.CONSUMABLE, FoodValues.ConsumableValues.MILK_BOTTLE));

    // Nông sản
    public static final Item ASPARAGUS_SEEDS = register("asparagus_seeds", p -> new BlockItem(EDBlocks.ASPARAGUS_CROP, p), new Item.Properties());
    public static final Item ASPARAGUS = register("asparagus", Item::new, food(2, 0.2F));
    public static final Item SWEET_POTATO = register("sweet_potato", p -> new BlockItem(EDBlocks.SWEET_POTATO_CROP, p), food(2, 0.2F));
    public static final Item CHILI_PEPPER_SEEDS = register("chili_pepper_seeds", p -> new BlockItem(EDBlocks.CHILI_PEPPER_CROP, p), new Item.Properties());
    public static final Item CHILI_PEPPER = register("chili_pepper", Item::new, food(2, 0.1F));
    public static final Item PEANUT = register("peanut", p -> new BlockItem(EDBlocks.PEANUT_CROP, p), food(1, 0.0F));
    public static final Item CRANBERRIES = register("cranberries", p -> new LilypadCropItem(EDBlocks.CRANBERRY_PLANT, p), food(2, 0.5F));
    public static final Item BAKED_SWEET_POTATO = register("baked_sweet_potato", Item::new, food(6, 0.4F));

    public static final Item CHEESE_WHEEL = block(EDBlocks.CHEESE_WHEEL);
    public static final Item CHEESE_SLICE = register("cheese_slice", Item::new, food(2, 0.2F));
    public static final Item GOAT_CHEESE_WHEEL = block(EDBlocks.GOAT_CHEESE_WHEEL);
    public static final Item GOAT_CHEESE_SLICE = register("goat_cheese_slice", Item::new, food(2, 0.2F));

    public static final Item CHEESE_SANDWICH = register("cheese_sandwich", Item::new, food(5, 0.3F));
    public static final Item GRILLED_CHEESE = register("grilled_cheese", Item::new, food(8, 0.5F));
    public static final Item CRANBERRY_GOAT_CHEESE_TOAST = register("cranberry_goat_cheese_toast", Item::new, food(4, 0.6F));

    public static final Item PEANUT_BUTTER = register("peanut_butter", Item::new, food(2, 0.3F).craftRemainder(Items.BOWL));
    public static final Item PEANUT_BUTTER_SANDWICH = register("peanut_butter_sandwich", Item::new, food(6, 0.4F));
    public static final Item PEANUT_BUTTER_HONEY_SANDWICH = register("peanut_butter_honey_sandwich", Item::new, food(7, 0.5F));
    public static final Item SWEET_BERRY_JELLY_SANDWICH = register("sweet_berry_jelly_sandwich", Item::new, food(7, 0.5F));
    public static final Item GLOW_BERRY_JELLY_SANDWICH = register("glow_berry_jelly_sandwich", Item::new, food(7, 0.5F));
    public static final Item CRANBERRY_JELLY_SANDWICH = register("cranberry_jelly_sandwich", Item::new, food(7, 0.6F));

    public static final Item SWEET_ROLL = register("sweet_roll", Item::new, food(5, 0.3F));
    public static final Item BERRY_SWEET_ROLL = register("berry_sweet_roll", Item::new, food(6, 0.5F));
    public static final Item GLOW_BERRY_SWEET_ROLL = register("glow_berry_sweet_roll", Item::new, food(6, 0.5F));

    public static final Item CRANBERRY_COBBLER = block(EDBlocks.CRANBERRY_COBBLER);
    public static final Item CRANBERRY_COBBLER_SLICE = register("cranberry_cobbler_slice", Item::new, pieSlice(3, 0.3F));
    public static final Item HONEYED_GOAT_CHEESE_TART = block(EDBlocks.HONEYED_GOAT_CHEESE_TART);
    public static final Item HONEYED_GOAT_CHEESE_TART_SLICE = register("honeyed_goat_cheese_tart_slice", Item::new, pieSlice(4, 0.5F));

    public static final Item CHOCOLATE_COOKIE = register("chocolate_cookie", Item::new, fastFood(2, 0.3F));
    public static final Item SUGAR_COOKIE = register("sugar_cookie", Item::new, fastFood(2, 0.3F));
    public static final Item SNICKERDOODLE = register("snickerdoodle", Item::new, fastFood(2, 0.4F));

    public static final Item CINNAMON_RICE = register("cinnamon_rice", ConsumableItem::new, food(7, 0.5F).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item CINNAMON_APPLES = register("cinnamon_apples", ConsumableItem::new, food(7, 0.5F).craftRemainder(Items.BOWL).stacksTo(16));

    public static final Item APPLE_JUICE = register("apple_juice", p -> new ConsumableItem(p, true), drink(MobEffects.SPEED));
    public static final Item SWEET_BERRY_JUICE = register("sweet_berry_juice", p -> new ConsumableItem(p, true), drink(MobEffects.HEALTH_BOOST));
    public static final Item GLOW_BERRY_JUICE = register("glow_berry_juice", p -> new ConsumableItem(p, true), drink(MobEffects.NIGHT_VISION));
    public static final Item CRANBERRY_JUICE = register("cranberry_juice", p -> new ConsumableItem(p, true), drink(MobEffects.ABSORPTION));

    public static final Item SWEET_BERRY_JELLY = register("sweet_berry_jelly", p -> new ConsumableItem(p, true), jelly(MobEffects.HEALTH_BOOST));
    public static final Item GLOW_BERRY_JELLY = register("glow_berry_jelly", p -> new ConsumableItem(p, true), jelly(MobEffects.NIGHT_VISION));
    public static final Item CRANBERRY_JELLY = register("cranberry_jelly", p -> new ConsumableItem(p, true), jelly(MobEffects.ABSORPTION));

    public static final Item PEANUT_SALAD = register("peanut_salad", p -> new ConsumableItem(p, true), bowl(8, 0.6F, FoodValues.ConsumableValues.MIXED_SALAD));
    public static final Item SWEET_POTATO_SALAD = register("sweet_potato_salad", p -> new ConsumableItem(p, true), bowl(8, 0.4F, FoodValues.ConsumableValues.MIXED_SALAD));
    public static final Item GOAT_CHEESE_BEETROOT_SALAD = register("goat_cheese_beetroot_salad", p -> new ConsumableItem(p, true), bowl(7, 0.3F, FoodValues.ConsumableValues.MIXED_SALAD));

    public static final Item ASPARAGUS_SOUP = register("asparagus_soup", p -> new ConsumableItem(p, true), bowl(10, 0.8F, comfort()));
    public static final Item ASPARAGUS_SOUP_CREAMY = register("asparagus_soup_creamy", p -> new ConsumableItem(p, true), bowl(11, 0.9F, comfort()));
    public static final Item PEANUT_HONEY_SOUP = register("peanut_honey_soup", p -> new ConsumableItem(p, true), bowl(10, 0.8F, comfort()));
    public static final Item MAC_AND_CHEESE = register("mac_and_cheese", p -> new ConsumableItem(p, true), bowl(12, 0.8F, comfort()));

    public static final Item ASPARAGUS_BACON_MEAL = register("asparagus_and_bacon_cheesy", p -> new ConsumableItem(p, true), bowl(10, 0.8F, FoodValues.ConsumableValues.NOURISHMENT_MEDIUM_DURATION));
    public static final Item ASPARAGUS_MUSHROOM_PASTA = register("asparagus_mushroom_pasta", p -> new ConsumableItem(p, true), bowl(12, 0.9F, FoodValues.ConsumableValues.NOURISHMENT_MEDIUM_DURATION));
    public static final Item ASPARAGUS_FRITTATA = register("asparagus_frittata", p -> new ConsumableItem(p, true), bowl(11, 0.8F, FoodValues.ConsumableValues.NOURISHMENT_MEDIUM_DURATION));
    public static final Item PEPERONATA = register("peperonata", p -> new ConsumableItem(p, true), bowl(12, 0.9F, FoodValues.ConsumableValues.NOURISHMENT_MEDIUM_DURATION));
    public static final Item CHILI_PEPPER_SALMON = register("chili_pepper_salmon", p -> new ConsumableItem(p, true), bowl(13, 1.0F, FoodValues.ConsumableValues.NOURISHMENT_MEDIUM_DURATION));
    public static final Item CRANBERRY_CHICKEN = register("cranberry_chicken", p -> new ConsumableItem(p, true), bowl(10, 0.8F, FoodValues.ConsumableValues.NOURISHMENT_MEDIUM_DURATION));
    public static final Item SWEET_POTATO_CASSEROLE = register("sweet_potato_casserole", p -> new ConsumableItem(p, true), bowl(11, 0.8F, FoodValues.ConsumableValues.NOURISHMENT_MEDIUM_DURATION));

    private static FoodProperties foodValues(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).build();
    }

    private static Item.Properties food(int nutrition, float saturation) {
        return new Item.Properties().food(foodValues(nutrition, saturation));
    }

    private static Item.Properties fastFood(int nutrition, float saturation) {
        return food(nutrition, saturation).component(DataComponents.CONSUMABLE, FoodValues.ConsumableValues.FAST_FOOD);
    }

    private static Item.Properties pieSlice(int nutrition, float saturation) {
        return food(nutrition, saturation).component(DataComponents.CONSUMABLE, FoodValues.ConsumableValues.PIE_SLICE);
    }

    private static Item.Properties bowl(int nutrition, float saturation, Consumable consumable) {
        return food(nutrition, saturation).component(DataComponents.CONSUMABLE, consumable).craftRemainder(Items.BOWL).stacksTo(16);
    }

    private static Consumable comfort() {
        return Consumables.defaultFood()
                .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModEffects.COMFORT, 2400, 0, false, false))).build();
    }

    private static Item.Properties drink(Holder<MobEffect> effect) {
        return food(1, 1.2F).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16).component(DataComponents.CONSUMABLE,
                Consumables.defaultDrink().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(effect, 200, 0))).build());
    }

    // Mứt trong Hũ thủy tinh: ăn xong trả lại hũ
    private static Item.Properties jelly(Holder<MobEffect> effect) {
        return food(3, 0.6F).craftRemainder(GLASS_JAR).stacksTo(16).component(DataComponents.CONSUMABLE,
                Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(effect, 400, 0))).build());
    }

    private static Item block(Block block) {
        Item item = blockItem(block);
        TAB.add(item);
        return item;
    }

    private static Item hiddenBlock(Block block) {
        return blockItem(block);
    }

    private static Item blockItem(Block block) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, BuiltInRegistries.BLOCK.getKey(block));
        return Registry.register(BuiltInRegistries.ITEM, key, new BlockItem(block, new Item.Properties().setId(key).useBlockDescriptionPrefix()));
    }

    private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, ExpandedDelight.loc(name));
        Item item = Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties.setId(key)));
        TAB.add(item);
        return item;
    }

    public static void init() {
    }
}
