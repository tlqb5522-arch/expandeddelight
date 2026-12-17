package ianm1647.expandeddelight.common.block;

import ianm1647.expandeddelight.common.registry.EDBlocks;
import ianm1647.expandeddelight.common.registry.EDItems;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

// Thùng phô mai đã ủ xong: bấm tay không lấy 2 bánh phô mai, thùng trở lại rỗng.
public class CheeseCaskBlock extends Block {
    public CheeseCaskBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        Item wheel = this == EDBlocks.GOAT_CHEESE_CASK ? EDItems.GOAT_CHEESE_WHEEL : EDItems.CHEESE_WHEEL;
        popResource(level, pos, new ItemStack(wheel, 2));
        level.setBlock(pos, EDBlocks.CASK.defaultBlockState(), 2);
        level.playSound(player, pos, SoundEvents.ITEM_FRAME_REMOVE_ITEM, SoundSource.BLOCKS, 1.0F, 1.0F);
        return InteractionResult.SUCCESS;
    }
}
