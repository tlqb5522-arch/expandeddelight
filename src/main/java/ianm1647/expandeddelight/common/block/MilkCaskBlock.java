package ianm1647.expandeddelight.common.block;

import ianm1647.expandeddelight.common.registry.EDBlocks;
import ianm1647.expandeddelight.common.registry.EDTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

// Thùng sữa ủ dần thành phô mai (8 nấc); khối kích hoạt ủ sữa (tag milk_activators) xung quanh giúp nhanh hơn.
public class MilkCaskBlock extends Block {
    public static final IntegerProperty FERMENTING = IntegerProperty.create("cheese_fermenting", 0, 7);

    public MilkCaskBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FERMENTING, 0));
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FERMENTING);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        float chance = 0.1F;
        for (BlockPos near : BlockPos.betweenClosed(pos.offset(-1, -1, -1), pos.offset(1, 1, 1))) {
            if (level.getBlockState(near).is(EDTags.MILK_ACTIVATORS)) {
                chance += 0.02F;
            }
        }
        if (random.nextFloat() > chance) {
            return;
        }
        int stage = state.getValue(FERMENTING);
        if (stage < 7) {
            level.setBlock(pos, state.setValue(FERMENTING, stage + 1), 3);
            return;
        }
        Block cheese = this == EDBlocks.GOAT_MILK_CASK ? EDBlocks.GOAT_CHEESE_CASK : EDBlocks.CHEESE_CASK;
        level.setBlock(pos, cheese.defaultBlockState(), 3);
        level.playSound(null, pos, SoundEvents.SLIME_SQUISH_SMALL, SoundSource.BLOCKS, 1.0F, 1.0F);
    }

    @Override
    protected boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    @Override
    protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction) {
        return 8 - state.getValue(FERMENTING);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextInt(10) == 0) {
            level.addParticle(ParticleTypes.EGG_CRACK, pos.getX() + random.nextFloat(), pos.getY() + 1.1, pos.getZ() + random.nextFloat(), 0, 0, 0);
        }
    }
}
