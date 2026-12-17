package ianm1647.expandeddelight.common.registry;

import ianm1647.expandeddelight.ExpandedDelight;
import net.fabricmc.fabric.api.object.builder.v1.block.type.BlockSetTypeBuilder;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public final class EDWoodTypes {
    private EDWoodTypes() {
    }

    public static final BlockSetType CINNAMON_SET = BlockSetTypeBuilder.copyOf(BlockSetType.OAK).build(ExpandedDelight.loc("cinnamon"));
    public static final WoodType CINNAMON = WoodTypeBuilder.copyOf(WoodType.OAK).register(ExpandedDelight.loc("cinnamon"), CINNAMON_SET);

    public static void init() {
    }
}
