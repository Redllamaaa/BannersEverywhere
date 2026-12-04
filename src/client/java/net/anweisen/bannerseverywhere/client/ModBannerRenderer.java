package net.anweisen.bannerseverywhere.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.anweisen.bannerseverywhere.hanging.HangingBannerBlock;
import net.anweisen.bannerseverywhere.side.SideBannerBlock;
import net.anweisen.bannerseverywhere.sideways.SidewaysBannerBlock;
import net.anweisen.bannerseverywhere.util.OrientationHelper;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.object.banner.BannerFlagModel;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BannerRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BannerRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.Unit;
import net.minecraft.world.level.block.BannerBlock;
import net.minecraft.world.level.block.WallBannerBlock;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.RotationSegment;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Renders the sideways, side and hanging banners. Model parts are laid out in the old (pre 1.21.2) banner
 * coordinates and positioned per type via the pose stack, as submitted models are drawn later.
 */
public class ModBannerRenderer implements BlockEntityRenderer<BannerBlockEntity, ModBannerRenderer.State> {

  public static class State extends BannerRenderState {
    Type type = Type.HANGING;
    Direction facing = Direction.NORTH;
    boolean inverted;
    float rotation;
    float swing;
  }

  enum Type {SIDEWAYS, SIDE, HANGING}

  private static final float S = 0.6666667F;

  private final SpriteGetter sprites;
  private final Model<Unit> pole = part("pole", 44, 0, -1, -30, -1, 2, 42, 2);
  private final Model<Unit> bar = part("bar", 0, 42, -10, -32, -1, 20, 2, 2);
  private final BannerFlagModel flag = new BannerFlagModel(flagRoot());
  private final BannerFlagModel staticFlag = new BannerFlagModel(flagRoot()) {
    @Override
    public void setupAnim(Float phase) {
    }
  };

  public ModBannerRenderer(BlockEntityRendererProvider.Context context) {
    this.sprites = context.sprites();
  }

  private static Model<Unit> part(String name, int u, int v, float x, float y, float z, float w, float h, float d) {
    MeshDefinition mesh = new MeshDefinition();
    mesh.getRoot().addOrReplaceChild(name, CubeListBuilder.create().texOffs(u, v).addBox(x, y, z, w, h, d), PartPose.ZERO);
    return new Model.Simple(LayerDefinition.create(mesh, 64, 64).bakeRoot(), RenderTypes::entitySolid);
  }

  private static ModelPart flagRoot() {
    MeshDefinition mesh = new MeshDefinition();
    mesh.getRoot().addOrReplaceChild("flag", CubeListBuilder.create().texOffs(0, 0).addBox(-10, 0, -2, 20, 40, 1), PartPose.ZERO);
    return LayerDefinition.create(mesh, 64, 64).bakeRoot();
  }

  @Override
  public State createRenderState() {
    return new State();
  }

  @Override
  public void extractRenderState(BannerBlockEntity entity, State state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
    BlockEntityRenderer.super.extractRenderState(entity, state, partialTicks, cameraPosition, breakProgress);
    BlockState blockState = entity.getBlockState();
    state.baseColor = entity.getBaseColor();
    state.patterns = entity.getPatterns();

    BlockPos pos = entity.getBlockPos();
    long time = entity.getLevel() != null ? entity.getLevel().getGameTime() : 0;
    long hash = pos.getX() * 7L + pos.getY() * 9L + pos.getZ() * 13L;
    state.phase = ((float) Math.floorMod(hash + time, 100L) + partialTicks) / 100.0F;
    state.swing = Mth.sin((hash + time + partialTicks) * 0.1F) * 2.0F;

    if (blockState.getBlock() instanceof SidewaysBannerBlock) state.type = Type.SIDEWAYS;
    else if (blockState.getBlock() instanceof SideBannerBlock) state.type = Type.SIDE;
    else state.type = Type.HANGING;

    if (state.type == Type.HANGING) {
      state.rotation = RotationSegment.convertToDegrees(blockState.getValue(BannerBlock.ROTATION));
    } else {
      state.facing = blockState.getValue(WallBannerBlock.FACING);
      state.inverted = blockState.getValue(OrientationHelper.ORIENTATION_PROPERTY) != state.facing.getCounterClockWise();
    }
  }

  @Override
  public void submit(State state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera) {
    int inv = state.inverted ? -1 : 1;
    pose.pushPose();
    switch (state.type) {
      case SIDEWAYS -> {
        pose.translate(0.5F, 0.5F, 0.5F);
        pose.rotateAround(Axis.YP.rotationDegrees(-state.facing.toYRot()), 0, 0, 0);
        pose.translate(0, 0, 1);
        pose.rotateAround(Axis.XP.rotationDegrees(-90), 0, 0, 0);
        pose.rotateAround(Axis.YP.rotationDegrees(inv * 90), 0, 0, 0);
        pose.translate(0, 0.166667, 0);
        pose.scale(S, -S, -S);

        model(collector, state, pole, Unit.INSTANCE, pose, -9F * inv, 0, 0);
        model(collector, state, bar, Unit.INSTANCE, pose, 0, 0, 0);
        pose.rotateAround(Axis.YP.rotationDegrees(state.swing), -0.9F * inv, 0, 0);
        pose.translate(0.3333F * inv / 16, -29.3333F / 16, 0.5F / 16);
        flag(collector, state, staticFlag, pose);
      }
      case SIDE -> {
        pose.translate(0.5F, -0.5F, 0.5F);
        pose.rotateAround(Axis.YP.rotationDegrees(-state.facing.toYRot()), 0, 0, 0);
        pose.rotateAround(Axis.YP.rotationDegrees(inv * 90), 0, 0, 0);
        pose.scale(S, -S, -S);

        pose.pushPose();
        pose.scale(1.2F, 1, 1);
        model(collector, state, bar, Unit.INSTANCE, pose, 0, 0, 0);
        pose.popPose();
        pose.translate(-1.33333F * inv / 16, -30F / 16, 1.5F / 16);
        flag(collector, state, flag, pose);
      }
      case HANGING -> {
        pose.translate(0.5F, -0.5F + 0.166667F, 0.5F);
        pose.rotateAround(Axis.YP.rotationDegrees(-state.rotation), 0, 0, 0);
        pose.scale(S, -S, -S);

        model(collector, state, bar, Unit.INSTANCE, pose, 0, 0, 0);
        pose.translate(0, -30F / 16, 1.5F / 16);
        flag(collector, state, flag, pose);
      }
    }
    pose.popPose();
  }

  private <T> void model(SubmitNodeCollector collector, State state, Model<T> model, T modelState, PoseStack pose, float px, float py, float pz) {
    pose.pushPose();
    pose.translate(px / 16, py / 16, pz / 16);
    collector.submitModel(model, modelState, pose, state.lightCoords, OverlayTexture.NO_OVERLAY, -1, Sheets.BANNER_BASE, this.sprites, 0);
    pose.popPose();
  }

  private void flag(SubmitNodeCollector collector, State state, BannerFlagModel model, PoseStack pose) {
    collector.submitModel(model, state.phase, pose, state.lightCoords, OverlayTexture.NO_OVERLAY, -1, Sheets.BANNER_BASE, this.sprites, 0);
    BannerRenderer.submitPatterns(this.sprites, pose, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, model, state.phase, true, state.baseColor, state.patterns);
  }
}
