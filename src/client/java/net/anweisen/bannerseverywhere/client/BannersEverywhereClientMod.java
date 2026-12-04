package net.anweisen.bannerseverywhere.client;

import net.anweisen.bannerseverywhere.BannersEverywhereMod;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public class BannersEverywhereClientMod implements ClientModInitializer {

  @Override
  public void onInitializeClient() {
    for (BannersEverywhereMod.Type type : BannersEverywhereMod.Type.values()) {
      BlockEntityRenderers.register(BannersEverywhereMod.getBannerType(type), ModBannerRenderer::new);
    }
  }
}