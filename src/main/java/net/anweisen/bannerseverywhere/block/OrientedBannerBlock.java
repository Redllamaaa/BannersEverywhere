package net.anweisen.bannerseverywhere.block;

import net.anweisen.bannerseverywhere.util.OrientationHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WallBannerBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

/** Wall banner with an extra orientation property; used for both the side and the sideways banners. */
public class OrientedBannerBlock extends WallBannerBlock {

  private static final double OUTLINE_WIDTH = 2, HEIGHT_MARGIN = 1.5;
  private static final VoxelShape SHAPE_Z = Block.box(8 - OUTLINE_WIDTH, HEIGHT_MARGIN, 0, 8 + OUTLINE_WIDTH, 16 - HEIGHT_MARGIN, 16);
  private static final VoxelShape SHAPE_X = Block.box(0, HEIGHT_MARGIN, 8 - OUTLINE_WIDTH, 16, 16 - HEIGHT_MARGIN, 8 + OUTLINE_WIDTH);

  private final Supplier<? extends BlockEntityType<?>> type;

  public OrientedBannerBlock(DyeColor color, Properties settings, Supplier<? extends BlockEntityType<?>> type) {
    super(color, settings);
    this.type = type;
    this.registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(OrientationHelper.ORIENTATION_PROPERTY, Direction.WEST));
  }

  @Override
  protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
    builder.add(FACING, OrientationHelper.ORIENTATION_PROPERTY);
  }

  @Override
  @Nullable
  public BlockState getStateForPlacement(BlockPlaceContext context) {
    return OrientationHelper.getPlacementStateWithFacingAndOrientation(context, this.defaultBlockState());
  }

  @Override
  public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
    return type.get().create(pos, state);
  }

  @Override
  protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
    return state.getValue(FACING).getAxis() == Direction.Axis.Z ? SHAPE_Z : SHAPE_X;
  }
}
