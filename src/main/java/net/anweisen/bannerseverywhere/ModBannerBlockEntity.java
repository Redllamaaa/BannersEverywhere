package net.anweisen.bannerseverywhere;

import net.anweisen.bannerseverywhere.block.OrientedBannerBlock;
import net.anweisen.bannerseverywhere.hanging.HangingBannerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class ModBannerBlockEntity extends BannerBlockEntity {

  public ModBannerBlockEntity(BlockPos pos, BlockState state) {
    super(pos, state);
  }

  // derived from the block state, not a field: getType() is called from the super constructor (e.g. by Lithium)
  public BannersEverywhereMod.Type kind() {
    return BannersEverywhereMod.typeOf(getBlockState().getBlock());
  }

  // runs inside the super constructor (before fields are set) against vanilla's banner type, which lacks our blocks
  @Override
  public boolean isValidBlockState(BlockState state) {
    return state.getBlock() instanceof OrientedBannerBlock || state.getBlock() instanceof HangingBannerBlock || super.isValidBlockState(state);
  }

  @Override
  public BlockEntityType<?> getType() {
    return BannersEverywhereMod.getBannerType(kind());
  }
}
