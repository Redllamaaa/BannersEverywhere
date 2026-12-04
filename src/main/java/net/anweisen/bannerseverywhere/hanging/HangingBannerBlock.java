package net.anweisen.bannerseverywhere.hanging;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BannerBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/**
 * @author anweisen | https://github.com/anweisen
 * @since 1.0
 */
public class HangingBannerBlock extends BannerBlock {

  public HangingBannerBlock(DyeColor dyeColor, Properties settings) {
    super(dyeColor, settings);
  }

  @Override
  protected boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
    return world.getBlockState(pos.above()).isSolid();
  }

  @Override
  public BlockState getStateForPlacement(BlockPlaceContext context) {
    return super.getStateForPlacement(context);
  }

  @Override
  public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
    return new HangingBannerBlockEntity(pos, state);
  }
}
