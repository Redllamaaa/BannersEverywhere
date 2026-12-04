package net.anweisen.bannerseverywhere;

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

  @Override
  public BlockEntityType<?> getType() {
    return BannersEverywhereMod.getBannerType(kind);
  }
}
