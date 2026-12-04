package net.anweisen.bannerseverywhere.sideways;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import net.anweisen.bannerseverywhere.util.OrientationHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WallBannerBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;
import java.util.Map;

/**
 * @author anweisen | https://github.com/anweisen
 * @since 1.0
 */
public class SidewaysBannerBlock extends WallBannerBlock {

  private static final double OUTLINE_WIDTH = 2, HEIGHT_MARGIN = 1.5;
  private static final Map<Direction, VoxelShape> FACING_TO_SHAPE = Maps.newEnumMap(ImmutableMap.of(
    Direction.NORTH, Block.box(8 - OUTLINE_WIDTH, HEIGHT_MARGIN, 0, 8 + OUTLINE_WIDTH, 16 - HEIGHT_MARGIN, 16),
    Direction.SOUTH, Block.box(8 - OUTLINE_WIDTH, HEIGHT_MARGIN, 0, 8 + OUTLINE_WIDTH, 16 - HEIGHT_MARGIN, 16),
    Direction.WEST, Block.box(0, HEIGHT_MARGIN, 8 - OUTLINE_WIDTH, 16, 16 - HEIGHT_MARGIN, 8 + OUTLINE_WIDTH),
    Direction.EAST, Block.box(0, HEIGHT_MARGIN, 8 - OUTLINE_WIDTH, 16, 16 - HEIGHT_MARGIN, 8 + OUTLINE_WIDTH))
  );

  public SidewaysBannerBlock(DyeColor color, Properties settings) {
    super(color, settings);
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
    return new SidewaysBannerBlockEntity(pos, state, this.getColor());
  }

  @Override
  protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
    return FACING_TO_SHAPE.get(state.getValue(FACING));
  }
}
