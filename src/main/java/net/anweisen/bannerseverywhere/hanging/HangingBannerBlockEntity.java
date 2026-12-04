package net.anweisen.bannerseverywhere.hanging;

import net.anweisen.bannerseverywhere.BannersEverywhereMod;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

/**
 * @author anweisen | https://github.com/anweisen
 * @since 1.0
 */
public class HangingBannerBlockEntity extends BannerBlockEntity {

  public HangingBannerBlockEntity(BlockPos pos, BlockState state, DyeColor baseColor) {
    super(pos, state, baseColor);
  }

  public HangingBannerBlockEntity(BlockPos pos, BlockState state) {
    super(pos, state);
  }

  @Override
  public boolean isValidBlockState(BlockState state) {
    return state.getBlock() instanceof HangingBannerBlock || super.isValidBlockState(state);
  }

  @Override
  public BlockEntityType<?> getType() {
    return BannersEverywhereMod.HANGING_BANNER_TYPE;
  }

}
