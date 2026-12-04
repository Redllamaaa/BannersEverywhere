package net.anweisen.bannerseverywhere.hanging;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BannerBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.Supplier;

public class HangingBannerBlock extends BannerBlock {

  private final Supplier<? extends BlockEntityType<?>> type;

  public HangingBannerBlock(DyeColor dyeColor, Properties settings, Supplier<? extends BlockEntityType<?>> type) {
    super(dyeColor, settings);
    this.type = type;
  }

  @Override
  protected boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
    return world.getBlockState(pos.above()).isSolid();
  }

  @Override
  public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
    return type.get().create(pos, state);
  }
}
