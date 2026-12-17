package ianm1647.expandeddelight;

import ianm1647.expandeddelight.common.event.EDEvents;
import ianm1647.expandeddelight.common.registry.EDBlockEntityTypes;
import ianm1647.expandeddelight.common.registry.EDBlocks;
import ianm1647.expandeddelight.common.registry.EDEntityTypes;
import ianm1647.expandeddelight.common.registry.EDItems;
import ianm1647.expandeddelight.common.registry.EDMenuTypes;
import ianm1647.expandeddelight.common.registry.EDRecipes;
import ianm1647.expandeddelight.common.registry.EDWoodTypes;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Bản port 26.3 (Fabric). Bỏ sổ công thức của Máy ép (cần Fabric-ASM chèn enum), JEI, datagen; bộ đặt lá cây Quế
// dùng lá kiểu vanilla trong JSON; Tủ gỗ quế dùng khối Tủ của Farmer's Delight.
public class ExpandedDelight implements ModInitializer {
    public static final String MODID = "expandeddelight";
    public static final Logger LOGGER = LoggerFactory.getLogger(MODID);

    @Override
    public void onInitialize() {
        EDWoodTypes.init();
        EDBlocks.init();
        EDItems.init();
        EDBlockEntityTypes.init();
        EDMenuTypes.init();
        EDRecipes.init();
        EDEntityTypes.init();
        EDEvents.init();
    }

    public static Identifier loc(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }
}
