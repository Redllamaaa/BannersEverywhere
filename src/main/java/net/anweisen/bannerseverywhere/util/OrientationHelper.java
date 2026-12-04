package net.anweisen.bannerseverywhere.util;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.EnumProperty;

/**
 * @author anweisen | https://github.com/anweisen
 * @since 1.1
 */
public class OrientationHelper {

  public static final EnumProperty<Direction> ORIENTATION_PROPERTY = EnumProperty.create("orientation", Direction.class, Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST);

  public static BlockState getPlacementStateWithFacingAndOrientation(BlockPlaceContext context, BlockState defaultState) {
    LevelReader worldView = context.getLevel();
    BlockPos blockPos = context.getClickedPos();
    Direction[] directions = context.getNearestLookingDirections();

    for (Direction direction : directions) {
      if (direction.getAxis().isHorizontal()) {
        Direction facing = direction.getOpposite();
        defaultState = defaultState.setValue(HorizontalDirectionalBlock.FACING, facing);
        if (defaultState.canSurvive(worldView, blockPos)) {
          return defaultState.setValue(OrientationHelper.ORIENTATION_PROPERTY, OrientationHelper.calculateNearerOrientationDirection(direction, context.getRotation()));
        }
      }
    }

    return null;
  }

  public static Direction calculateNearerOrientationDirection(Direction currentDirection, float yaw) {
    float normalizedYaw = Math.abs(yaw + 360) % 360;

    Direction clockwiseDirection = currentDirection.getClockWise();
    Direction counterclockwiseDirection = currentDirection.getCounterClockWise();

    float clockwiseYaw = clockwiseDirection.toYRot();
    float counterclockwiseYaw = counterclockwiseDirection.toYRot();
    if (clockwiseYaw == 0 && normalizedYaw > 180) clockwiseYaw = 360;
    if (counterclockwiseYaw == 0 && normalizedYaw > 180) counterclockwiseYaw = 360;

    float clockwiseDiff = Math.abs((normalizedYaw - clockwiseYaw) % 360);
    float counterclockwiseDiff = Math.abs((normalizedYaw - counterclockwiseYaw) % 360);

    // get direction further away
    return (clockwiseDiff < counterclockwiseDiff) ? counterclockwiseDirection : clockwiseDirection;
  }
}
