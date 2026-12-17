package ianm1647.expandeddelight.client;

import ianm1647.expandeddelight.ExpandedDelight;
import ianm1647.expandeddelight.common.registry.EDEntityTypes;
import ianm1647.expandeddelight.common.registry.EDMenuTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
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
        MenuScreens.register(EDMenuTypes.JUICER, JuicerScreen::new);
        ModelLayerRegistry.registerModelLayer(CINNAMON_BOAT, BoatModel::createBoatModel);
        ModelLayerRegistry.registerModelLayer(CINNAMON_CHEST_BOAT, BoatModel::createChestBoatModel);
        EntityRendererRegistry.register(EDEntityTypes.CINNAMON_BOAT, context -> new BoatRenderer(context, CINNAMON_BOAT));
        EntityRendererRegistry.register(EDEntityTypes.CINNAMON_CHEST_BOAT, context -> new BoatRenderer(context, CINNAMON_CHEST_BOAT));
    }
}
