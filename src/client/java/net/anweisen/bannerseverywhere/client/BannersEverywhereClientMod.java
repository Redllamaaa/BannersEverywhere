package net.anweisen.bannerseverywhere.client;

import net.anweisen.bannerseverywhere.BannersEverywhereMod;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.anweisen.bannerseverywhere.ModBannerBlockEntity;

public class BannersEverywhereClientMod implements ClientModInitializer {

  @Override
  public void onInitializeClient() {
    for (BannersEverywhereMod.Type type : BannersEverywhereMod.Type.values()) {
      var blockEntityType = BannersEverywhereMod.getBannerType(type);
      BlockEntityRendererProvider<ModBannerBlockEntity, ModBannerRenderer.State> provider = new BlockEntityRendererProvider<>() { // distinct instance per type: the registry rejects duplicate values
        @Override public ModBannerRenderer create(BlockEntityRendererProvider.Context context) { return new ModBannerRenderer(context); }
      };
      Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(blockEntityType), provider);
    }
  }
}
