package ianm1647.expandeddelight.common.registry;

import ianm1647.expandeddelight.ExpandedDelight;
import ianm1647.expandeddelight.common.menu.JuicerMenu;
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.MenuType;

public final class EDMenuTypes {
    private EDMenuTypes() {
    }

    public static final MenuType<JuicerMenu> JUICER = Registry.register(BuiltInRegistries.MENU, ExpandedDelight.loc("juicer"),
            new ExtendedMenuType<>(JuicerMenu::new, BlockPos.STREAM_CODEC));

    public static void init() {
    }
}
