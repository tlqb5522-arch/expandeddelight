package ianm1647.expandeddelight.client;

import ianm1647.expandeddelight.ExpandedDelight;
import ianm1647.expandeddelight.common.registry.EDEntityTypes;
import ianm1647.expandeddelight.common.registry.EDMenuTypes;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.renderer.entity.BoatRenderer;

public class ExpandedDelightClient implements ClientModInitializer {
    // Ảnh thuyền lấy theo tên lớp mô hình: textures/entity/boat/cinnamon.png, textures/entity/chest_boat/cinnamon.png
    public static final ModelLayerLocation CINNAMON_BOAT = new ModelLayerLocation(ExpandedDelight.loc("boat/cinnamon"), "main");
    public static final ModelLayerLocation CINNAMON_CHEST_BOAT = new ModelLayerLocation(ExpandedDelight.loc("chest_boat/cinnamon"), "main");

    @Override
    public void onInitializeClient() {
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, BuiltInRegistries.MENU.getKey(EDMenuTypes.JUICER),
                (MenuScreens.ScreenConstructor<ianm1647.expandeddelight.common.menu.JuicerMenu, JuicerScreen>) JuicerScreen::new);
        ModelLayerRegistry.registerModelLayer(CINNAMON_BOAT, BoatModel::createBoatModel);
        ModelLayerRegistry.registerModelLayer(CINNAMON_CHEST_BOAT, BoatModel::createChestBoatModel);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, EDEntityTypes.CINNAMON_BOAT, context -> new BoatRenderer(context, CINNAMON_BOAT));
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, EDEntityTypes.CINNAMON_CHEST_BOAT, context -> new BoatRenderer(context, CINNAMON_CHEST_BOAT));
    }
}
