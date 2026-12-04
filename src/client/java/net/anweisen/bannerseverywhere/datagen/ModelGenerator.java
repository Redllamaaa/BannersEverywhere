package net.anweisen.bannerseverywhere.datagen;

import net.anweisen.bannerseverywhere.BannersEverywhereMod;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Blocks;

/**
 * @author anweisen | https://github.com/anweisen
 * @since 1.0
 */
public class ModelGenerator extends FabricModelProvider {

  public ModelGenerator(FabricPackOutput output) {
    super(output);
  }

  @Override
  public void generateBlockStateModels(BlockModelGenerators generator) {
    for (DyeColor color : DyeColor.values()) {
      generator.createParticleOnlyBlock(BannersEverywhereMod.getHangingBannerBlock(color), Blocks.OAK_PLANKS);
      generator.createParticleOnlyBlock(BannersEverywhereMod.getSidewaysBannerBlock(color), Blocks.OAK_PLANKS);
      generator.createParticleOnlyBlock(BannersEverywhereMod.getSideBannerBlock(color), Blocks.OAK_PLANKS);
    }
  }

  @Override
  public void generateItemModels(ItemModelGenerators generator) {
  }
}
