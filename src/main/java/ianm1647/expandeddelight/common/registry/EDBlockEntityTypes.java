package ianm1647.expandeddelight.common.registry;

import ianm1647.expandeddelight.ExpandedDelight;
import ianm1647.expandeddelight.common.block.entity.JuicerBlockEntity;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import vectorwing.farmersdelight.common.registry.ModBlockEntityTypes;

public final class EDBlockEntityTypes {
    private EDBlockEntityTypes() {
    }

    public static final BlockEntityType<JuicerBlockEntity> JUICER = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, ExpandedDelight.loc("juicer"),
            FabricBlockEntityTypeBuilder.create(JuicerBlockEntity::new, EDBlocks.JUICER).build());

    public static void init() {
        JuicerBlockEntity.init();
        // Biển hiệu và Tủ gỗ quế dùng thực thể khối sẵn có
        BlockEntityTypes.SIGN.addValidBlock(EDBlocks.CINNAMON_SIGN);
        BlockEntityTypes.SIGN.addValidBlock(EDBlocks.CINNAMON_WALL_SIGN);
        BlockEntityTypes.HANGING_SIGN.addValidBlock(EDBlocks.CINNAMON_CEILING_HANGING_SIGN);
        BlockEntityTypes.HANGING_SIGN.addValidBlock(EDBlocks.CINNAMON_WALL_HANGING_SIGN);
        ModBlockEntityTypes.CABINET.get().addValidBlock(EDBlocks.CINNAMON_CABINET);
    }
}
