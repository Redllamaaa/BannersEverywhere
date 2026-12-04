package net.anweisen.bannerseverywhere.side;

import net.anweisen.bannerseverywhere.BannersEverywhereMod;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

/**
 * @author anweisen | https://github.com/anweisen
 * @since 1.1
 */
public class SideBannerBlockEntity extends BannerBlockEntity {

  public SideBannerBlockEntity(BlockPos pos, BlockState state, DyeColor baseColor) {
    super(pos, state, baseColor);
  }

  public SideBannerBlockEntity(BlockPos pos, BlockState state) {
    super(pos, state);
  }

  @Override
  public boolean isValidBlockState(BlockState state) {
    return state.getBlock() instanceof SideBannerBlock || super.isValidBlockState(state);
  }

  @Override
  public BlockEntityType<?> getType() {
    return BannersEverywhereMod.SIDE_BANNER_TYPE;
  }

}
