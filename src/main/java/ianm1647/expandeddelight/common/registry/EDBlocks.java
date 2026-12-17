package ianm1647.expandeddelight.common.registry;

import ianm1647.expandeddelight.ExpandedDelight;
import ianm1647.expandeddelight.common.block.CaskBlock;
import ianm1647.expandeddelight.common.block.CheeseCaskBlock;
import ianm1647.expandeddelight.common.block.CranberryPlantBlock;
import ianm1647.expandeddelight.common.block.EDCropBlock;
import ianm1647.expandeddelight.common.block.JuicerBlock;
import ianm1647.expandeddelight.common.block.MilkCaskBlock;
import java.util.Optional;
import net.minecraft.util.random.WeightedList;
import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.CeilingHangingSignBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.TintedParticleLeavesBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.WallHangingSignBlock;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.material.MapColor;
import vectorwing.farmersdelight.common.block.CabinetBlock;
import vectorwing.farmersdelight.common.block.PieBlock;
import vectorwing.farmersdelight.common.block.WildCropBlock;

public final class EDBlocks {
    private EDBlocks() {
    }

    private static final ResourceKey<Feature> CINNAMON_TREE_FEATURE = ResourceKey.create(Registries.FEATURE, ExpandedDelight.loc("cinnamon_tree"));
    public static final TreeGrower CINNAMON_TREE = new TreeGrower(ExpandedDelight.MODID + ":cinnamon", WeightedList.of(),
            WeightedList.of(CINNAMON_TREE_FEATURE), WeightedList.of(CINNAMON_TREE_FEATURE), CINNAMON_TREE_FEATURE);

    // Gỗ quế
    public static final Block CINNAMON_SAPLING = register("cinnamon_sapling", p -> new SaplingBlock(CINNAMON_TREE, p), copy(Blocks.OAK_SAPLING));
    public static final Block CINNAMON_LEAVES = register("cinnamon_leaves", p -> new TintedParticleLeavesBlock(0.01F, p), copy(Blocks.OAK_LEAVES));
    public static final Block CINNAMON_LOG = register("cinnamon_log", RotatedPillarBlock::new, copy(Blocks.OAK_LOG));
    public static final Block CINNAMON_WOOD = register("cinnamon_wood", RotatedPillarBlock::new, copy(Blocks.OAK_WOOD));
    public static final Block CINNAMON_STRIPPED_LOG = register("stripped_cinnamon_log", RotatedPillarBlock::new, copy(Blocks.STRIPPED_OAK_LOG));
    public static final Block CINNAMON_STRIPPED_WOOD = register("stripped_cinnamon_wood", RotatedPillarBlock::new, copy(Blocks.STRIPPED_OAK_WOOD));
    public static final Block CINNAMON_PLANKS = register("cinnamon_planks", Block::new, copy(Blocks.OAK_PLANKS));
    public static final Block CINNAMON_STAIRS = register("cinnamon_stairs", p -> new StairBlock(CINNAMON_PLANKS.defaultBlockState(), p), copy(Blocks.OAK_STAIRS));
    public static final Block CINNAMON_SLAB = register("cinnamon_slab", SlabBlock::new, copy(Blocks.OAK_SLAB));
    public static final Block CINNAMON_FENCE = register("cinnamon_fence", FenceBlock::new, copy(Blocks.OAK_FENCE));
    public static final Block CINNAMON_FENCE_GATE = register("cinnamon_fence_gate", p -> new FenceGateBlock(EDWoodTypes.CINNAMON, p), copy(Blocks.OAK_FENCE_GATE));
    public static final Block CINNAMON_DOOR = register("cinnamon_door", p -> new DoorBlock(EDWoodTypes.CINNAMON_SET, p), copy(Blocks.OAK_DOOR));
    public static final Block CINNAMON_TRAPDOOR = register("cinnamon_trapdoor", p -> new TrapDoorBlock(EDWoodTypes.CINNAMON_SET, p), copy(Blocks.OAK_TRAPDOOR));
    public static final Block CINNAMON_PRESSURE_PLATE = register("cinnamon_pressure_plate", p -> new PressurePlateBlock(EDWoodTypes.CINNAMON_SET, p), copy(Blocks.OAK_PRESSURE_PLATE));
    public static final Block CINNAMON_BUTTON = register("cinnamon_button", p -> new ButtonBlock(EDWoodTypes.CINNAMON_SET, 30, p), copy(Blocks.OAK_BUTTON));
    public static final Block CINNAMON_SIGN = register("cinnamon_sign", p -> new StandingSignBlock(EDWoodTypes.CINNAMON, p), copy(Blocks.OAK_SIGN));
    public static final Block CINNAMON_WALL_SIGN = register("cinnamon_wall_sign", p -> new WallSignBlock(EDWoodTypes.CINNAMON, p), copy(Blocks.OAK_WALL_SIGN));
    public static final Block CINNAMON_CEILING_HANGING_SIGN = register("cinnamon_ceiling_hanging_sign", p -> new CeilingHangingSignBlock(EDWoodTypes.CINNAMON, p), copy(Blocks.OAK_HANGING_SIGN));
    public static final Block CINNAMON_WALL_HANGING_SIGN = register("cinnamon_wall_hanging_sign", p -> new WallHangingSignBlock(EDWoodTypes.CINNAMON, p), copy(Blocks.OAK_WALL_HANGING_SIGN));
    public static final Block CINNAMON_CABINET = register("cinnamon_cabinet", CabinetBlock::new, copy(Blocks.BARREL));

    // Máy ép, thùng ủ phô mai
    public static final Block JUICER = register("juicer", JuicerBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(0.5F, 1.0F).sound(SoundType.BAMBOO_WOOD));
    public static final Block CASK = register("cask", CaskBlock::new, caskProps());
    public static final Block MILK_CASK = register("milk_cask", MilkCaskBlock::new, caskProps());
    public static final Block CHEESE_CASK = register("cheese_cask", CheeseCaskBlock::new, caskProps());
    public static final Block GOAT_MILK_CASK = register("goat_milk_cask", MilkCaskBlock::new, caskProps());
    public static final Block GOAT_CHEESE_CASK = register("goat_cheese_cask", CheeseCaskBlock::new, caskProps());

    public static final Block CHEESE_WHEEL = register("cheese_wheel", p -> new PieBlock(p, () -> EDItems.CHEESE_SLICE), copy(Blocks.CAKE));
    public static final Block GOAT_CHEESE_WHEEL = register("goat_cheese_wheel", p -> new PieBlock(p, () -> EDItems.GOAT_CHEESE_SLICE), copy(Blocks.CAKE));
    public static final Block CRANBERRY_COBBLER = register("cranberry_cobbler", p -> new PieBlock(p, () -> EDItems.CRANBERRY_COBBLER_SLICE), copy(Blocks.CAKE));
    public static final Block HONEYED_GOAT_CHEESE_TART = register("honeyed_goat_cheese_tart", p -> new PieBlock(p, () -> EDItems.HONEYED_GOAT_CHEESE_TART_SLICE), copy(Blocks.CAKE));

    // Thùng nông sản
    public static final Block ASPARAGUS_CRATE = register("asparagus_crate", Block::new, crateProps());
    public static final Block SWEET_POTATO_CRATE = register("sweet_potato_crate", Block::new, crateProps());
    public static final Block CHILI_PEPPER_CRATE = register("chili_pepper_crate", Block::new, crateProps());
    public static final Block CRANBERRY_BAG = register("cranberry_bag", Block::new, copy(Blocks.WOOL.red()));

    // Cây dại
    public static final Block WILD_ASPARAGUS = register("wild_asparagus", p -> new WildCropBlock(MobEffects.ABSORPTION, 6, p), copy(Blocks.TALL_GRASS));
    public static final Block WILD_SWEET_POTATO = register("wild_sweet_potato", p -> new WildCropBlock(MobEffects.OOZING, 6, p), copy(Blocks.TALL_GRASS));
    public static final Block WILD_CHILI_PEPPER = register("wild_chili_pepper", p -> new WildCropBlock(MobEffects.NAUSEA, 6, p), copy(Blocks.TALL_GRASS));
    public static final Block WILD_PEANUTS = register("wild_peanuts", p -> new WildCropBlock(MobEffects.RESISTANCE, 6, p), copy(Blocks.TALL_GRASS));

    public static final Block SALT_ORE = register("salt_ore", p -> new DropExperienceBlock(UniformInt.of(0, 2), p),
            BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(3.0F, 3.0F).sound(SoundType.STONE).requiresCorrectToolForDrops());
    public static final Block DEEPSLATE_SALT_ORE = register("deepslate_salt_ore", p -> new DropExperienceBlock(UniformInt.of(0, 2), p),
            BlockBehaviour.Properties.of().mapColor(MapColor.DEEPSLATE).strength(4.5F, 3.0F).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops());

    // Cây trồng
    public static final Block CRANBERRY_PLANT = register("cranberry_plant", CranberryPlantBlock::new,
            copy(Blocks.LILY_PAD).mapColor(MapColor.PLANT).sound(SoundType.LILY_PAD).noCollision().instabreak().randomTicks());
    public static final Block ASPARAGUS_CROP = register("asparagus_crop", p -> new EDCropBlock(() -> EDItems.ASPARAGUS_SEEDS, p), cropProps());
    public static final Block SWEET_POTATO_CROP = register("sweet_potato_crop", p -> new EDCropBlock(() -> EDItems.SWEET_POTATO, p), cropProps());
    public static final Block CHILI_PEPPER_CROP = register("chili_pepper_crop", p -> new EDCropBlock(() -> EDItems.CHILI_PEPPER_SEEDS, p), cropProps());
    public static final Block PEANUT_CROP = register("peanut_crop", p -> new EDCropBlock(() -> EDItems.PEANUT, p), cropProps());

    private static BlockBehaviour.Properties copy(Block block) {
        return BlockBehaviour.Properties.ofFullCopy(block);
    }

    private static BlockBehaviour.Properties caskProps() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(1.0F, 1.0F).sound(SoundType.CHERRY_WOOD);
    }

    private static BlockBehaviour.Properties crateProps() {
        return copy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD);
    }

    private static BlockBehaviour.Properties cropProps() {
        return copy(Blocks.WHEAT).instabreak().randomTicks().noCollision();
    }

    private static Block register(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, ExpandedDelight.loc(name));
        return Registry.register(BuiltInRegistries.BLOCK, key, factory.apply(properties.setId(key)));
    }

    public static void init() {
    }
}
