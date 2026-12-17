package ianm1647.expandeddelight.common.event;

import ianm1647.expandeddelight.ExpandedDelight;
import ianm1647.expandeddelight.common.registry.EDBlocks;
import ianm1647.expandeddelight.common.registry.EDItems;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBiomeTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.goat.Goat;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import java.util.Map;

public final class EDEvents {
    private EDEvents() {
    }

    public static final ResourceKey<CreativeModeTab> TAB = ResourceKey.create(Registries.CREATIVE_MODE_TAB, ExpandedDelight.loc("main"));

    // Rương làng vanilla -> bảng loot thêm của mod
    private static final Map<ResourceKey<LootTable>, String> CHEST_LOOT = Map.of(
            BuiltInLootTables.VILLAGE_DESERT_HOUSE, "village_desert_house",
            BuiltInLootTables.VILLAGE_PLAINS_HOUSE, "village_plains_house",
            BuiltInLootTables.VILLAGE_SAVANNA_HOUSE, "village_savanna_house",
            BuiltInLootTables.VILLAGE_SNOWY_HOUSE, "village_snowy_house",
            BuiltInLootTables.VILLAGE_TAIGA_HOUSE, "village_taiga_house");

    public static void init() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TAB, FabricCreativeModeTab.builder()
                .title(Component.translatable("itemGroup.expandeddelight"))
                .icon(() -> new ItemStack(EDItems.JUICER))
                .displayItems((parameters, output) -> EDItems.TAB.forEach(output::accept))
                .build());

        // Cây dại, cây Quế, muối (bản Fabric gốc chưa thêm vào thế giới; lấy quần xã theo bản NeoForge)
        feature("patch_wild_asparagus", ConventionalBiomeTags.IS_PLAINS, GenerationStep.Decoration.VEGETAL_DECORATION);
        feature("patch_wild_chili_pepper", ConventionalBiomeTags.IS_DESERT, GenerationStep.Decoration.VEGETAL_DECORATION);
        feature("patch_wild_peanuts", ConventionalBiomeTags.IS_SAVANNA, GenerationStep.Decoration.VEGETAL_DECORATION);
        feature("patch_wild_sweet_potato", ConventionalBiomeTags.IS_JUNGLE, GenerationStep.Decoration.VEGETAL_DECORATION);
        feature("patch_cranberries", ConventionalBiomeTags.IS_SWAMP, GenerationStep.Decoration.VEGETAL_DECORATION);
        feature("cinnamon_tree", ConventionalBiomeTags.IS_JUNGLE, GenerationStep.Decoration.VEGETAL_DECORATION);
        feature("salt_ore", ConventionalBiomeTags.IS_OCEAN, GenerationStep.Decoration.UNDERGROUND_ORES);

        LootTableEvents.MODIFY.register((key, table, source, registries) -> {
            String extra = CHEST_LOOT.get(key);
            if (extra != null && source.isBuiltin()) {
                table.withPool(LootPool.lootPool().add(NestedLootTable.lootTableReference(registries.getOrThrow(
                        ResourceKey.create(Registries.LOOT_TABLE, ExpandedDelight.loc("chests/" + extra)))).build()));
            }
        });

        // Lột vỏ khúc gỗ Quế bằng rìu: rơi Que quế
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            ItemStack stack = player.getItemInHand(hand);
            if (!stack.is(net.minecraft.tags.ItemTags.AXES)) {
                return InteractionResult.PASS;
            }
            BlockPos pos = hit.getBlockPos();
            BlockState state = level.getBlockState(pos);
            Block stripped = state.is(EDBlocks.CINNAMON_LOG) ? EDBlocks.CINNAMON_STRIPPED_LOG
                    : state.is(EDBlocks.CINNAMON_WOOD) ? EDBlocks.CINNAMON_STRIPPED_WOOD : null;
            if (stripped == null) {
                return InteractionResult.PASS;
            }
            if (!level.isClientSide()) {
                Block.popResource(level, pos, new ItemStack(EDItems.CINNAMON_STICK, state.is(EDBlocks.CINNAMON_LOG) ? 2 : 3));
                level.setBlock(pos, stripped.withPropertiesOf(state), 11);
                stack.hurtAndBreak(1, player, hand);
            }
            level.playSound(player, pos, SoundEvents.AXE_STRIP.value(), SoundSource.BLOCKS, 1.0F, 1.0F);
            return InteractionResult.SUCCESS;
        });

        // Vắt sữa Dê bằng Xô ra Xô sữa dê
        UseEntityCallback.EVENT.register((player, level, hand, entity, hit) -> {
            ItemStack stack = player.getItemInHand(hand);
            if (stack.is(Items.BUCKET) && entity instanceof Goat goat && !goat.isBaby()) {
                player.playSound(SoundEvents.GOAT_MILK, 1.0F, 1.0F);
                player.setItemInHand(hand, ItemUtils.createFilledResult(stack, player, new ItemStack(EDItems.GOAT_MILK_BUCKET)));
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.PASS;
        });
    }

    private static void feature(String placed, TagKey<Biome> biomes, GenerationStep.Decoration step) {
        BiomeModifications.addFeature(BiomeSelectors.tag(biomes), step,
                ResourceKey.create(Registries.PLACED_FEATURE, ExpandedDelight.loc(placed)));
    }
}
