package ianm1647.expandeddelight.common.registry;

import ianm1647.expandeddelight.ExpandedDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public final class EDTags {
    private EDTags() {
    }

    public static final TagKey<Item> VALID_JUICER_CONTAINERS = TagKey.create(Registries.ITEM, ExpandedDelight.loc("valid_juicer_containers"));
    public static final TagKey<Block> MILK_ACTIVATORS = TagKey.create(Registries.BLOCK, ExpandedDelight.loc("milk_activators"));
}
