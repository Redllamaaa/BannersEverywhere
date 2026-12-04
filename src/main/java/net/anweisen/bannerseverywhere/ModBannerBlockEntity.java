package net.anweisen.bannerseverywhere;

import net.anweisen.bannerseverywhere.block.OrientedBannerBlock;
import net.anweisen.bannerseverywhere.hanging.HangingBannerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class ModBannerBlockEntity extends BannerBlockEntity {

  public final BannersEverywhereMod.Type kind;

  public ModBannerBlockEntity(BannersEverywhereMod.Type kind, BlockPos pos, BlockState state) {
    super(pos, state);
    this.kind = kind;
  }

  // runs inside the super constructor (before fields are set) against vanilla's banner type, which lacks our blocks
  @Override
  public boolean isValidBlockState(BlockState state) {
    return state.getBlock() instanceof OrientedBannerBlock || state.getBlock() instanceof HangingBannerBlock || super.isValidBlockState(state);
  }

  @Override
  public BlockEntityType<?> getType() {
    return BannersEverywhereMod.getBannerType(kind);
  }
}
