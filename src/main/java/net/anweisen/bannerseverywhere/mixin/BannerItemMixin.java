package net.anweisen.bannerseverywhere.mixin;

import net.anweisen.bannerseverywhere.BannersEverywhereMod;
import net.minecraft.core.Direction;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * @author anweisen | https://github.com/anweisen
 * @since 1.0
 */
@Mixin(StandingAndWallBlockItem.class)
public abstract class BannerItemMixin extends BlockItem {

  public BannerItemMixin(Block block, Properties settings) {
    super(block, settings);
  }

  @Inject(method = "getPlacementState", at = @At("HEAD"), cancellable = true)
  protected void getPlacementState(BlockPlaceContext context, CallbackInfoReturnable<BlockState> callback) {
    if (context.getPlayer() == null) return;

    if ((StandingAndWallBlockItem) (BlockItem) this instanceof BannerItem item) {
      Direction side = context.getClickedFace();

      if (side != Direction.UP && side != Direction.DOWN) {
        double deltaY = context.getClickLocation().y() - context.getClickedPos().getY();
        BlockState state;
        if (deltaY < 0.25 || deltaY > 0.75) {
          state = BannersEverywhereMod.getBannerBlock(BannersEverywhereMod.Type.SIDE, item.getColor()).getStateForPlacement(context);
        } else if (context.getPlayer().isShiftKeyDown()) {
          state = BannersEverywhereMod.getBannerBlock(BannersEverywhereMod.Type.SIDEWAYS, item.getColor()).getStateForPlacement(context);
        } else {
          return;
        }
        callback.setReturnValue(state);
      } else if (side == Direction.DOWN) {
        BlockState state = BannersEverywhereMod.getBannerBlock(BannersEverywhereMod.Type.HANGING, item.getColor()).getStateForPlacement(context);
        callback.setReturnValue(state);
      }
    }
  }

}
