package net.anweisen.bannerseverywhere.client;

import net.anweisen.bannerseverywhere.BannersEverywhereMod;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public class BannersEverywhereClientMod implements ClientModInitializer {

  @Override
  public void onInitializeClient() {
    BlockEntityRenderers.register(BannersEverywhereMod.SIDEWAYS_BANNER_TYPE, ModBannerRenderer::new);
    BlockEntityRenderers.register(BannersEverywhereMod.SIDE_BANNER_TYPE, ModBannerRenderer::new);
    BlockEntityRenderers.register(BannersEverywhereMod.HANGING_BANNER_TYPE, ModBannerRenderer::new);
  }
}