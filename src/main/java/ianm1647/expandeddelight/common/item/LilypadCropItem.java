package ianm1647.expandeddelight.common.item;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

// Quả nam việt quất: nhìn vào nước nguồn thì trồng cây lên mặt nước, không thì ăn như thường.
public class LilypadCropItem extends Item {
    private final Block block;

    public LilypadCropItem(Block block, Properties properties) {
        super(properties);
        this.block = block;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        BlockHitResult hit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        if (hit.getType() == HitResult.Type.BLOCK && !player.isUnderWater()) {
            BlockPos pos = hit.getBlockPos();
            BlockPos above = pos.above();
            if (level.getFluidState(pos).isSource() && level.isEmptyBlock(above)
                    && block.defaultBlockState().canSurvive(level, above)) {
                if (!level.isClientSide()) {
                    level.setBlock(above, block.defaultBlockState(), 2);
                    stack.consume(1, player);
                    player.awardStat(Stats.ITEM_USED.get(this));
                }
                level.playSound(player, pos, SoundEvents.WET_GRASS.placeSound().orElseThrow().value(), SoundSource.BLOCKS, 1.0F, 1.0F);
                return InteractionResult.SUCCESS;
            }
        }
        return super.use(level, player, hand);
    }
}
