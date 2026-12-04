package net.anweisen.bannerseverywhere;

import net.anweisen.bannerseverywhere.hanging.HangingBannerBlock;
import net.anweisen.bannerseverywhere.hanging.HangingBannerBlockEntity;
import net.anweisen.bannerseverywhere.side.SideBannerBlock;
import net.anweisen.bannerseverywhere.side.SideBannerBlockEntity;
import net.anweisen.bannerseverywhere.sideways.SidewaysBannerBlock;
import net.anweisen.bannerseverywhere.sideways.SidewaysBannerBlockEntity;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.BiFunction;

public class BannersEverywhereMod implements ModInitializer {

  public static final String MOD_ID = "bannerseverywhere";

  private static final Map<DyeColor, Block> SIDEWAYS = new EnumMap<>(DyeColor.class);
  private static final Map<DyeColor, Block> SIDE = new EnumMap<>(DyeColor.class);
  private static final Map<DyeColor, Block> HANGING = new EnumMap<>(DyeColor.class);

  static {
    for (DyeColor color : DyeColor.values()) {
      SIDEWAYS.put(color, register(color, color.getName() + "_sideways_banner", Blocks.WALL_BANNER.pick(color), SidewaysBannerBlock::new));
      SIDE.put(color, register(color, color.getName() + "_side_banner", Blocks.WALL_BANNER.pick(color), SideBannerBlock::new));
      HANGING.put(color, register(color, color.getName() + "_hanging_banner", Blocks.BANNER.pick(color), HangingBannerBlock::new));
    }
  }

  public static final BlockEntityType<? extends BannerBlockEntity> SIDEWAYS_BANNER_TYPE = registerType("sideways_banner", SIDEWAYS, SidewaysBannerBlockEntity::new);
  public static final BlockEntityType<? extends BannerBlockEntity> SIDE_BANNER_TYPE = registerType("side_banner", SIDE, SideBannerBlockEntity::new);
  public static final BlockEntityType<? extends BannerBlockEntity> HANGING_BANNER_TYPE = registerType("hanging_banner", HANGING, HangingBannerBlockEntity::new);

  public static Block getSidewaysBannerBlock(DyeColor color) {
    return SIDEWAYS.get(color);
  }

  public static Block getSideBannerBlock(DyeColor color) {
    return SIDE.get(color);
  }

  public static Block getHangingBannerBlock(DyeColor color) {
    return HANGING.get(color);
  }

  private static Identifier id(String path) {
    return Identifier.fromNamespaceAndPath(MOD_ID, path);
  }

  private static Block register(DyeColor color, String name, Block copyFrom, BiFunction<DyeColor, BlockBehaviour.Properties, Block> factory) {
    ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, id(name));
    return Registry.register(BuiltInRegistries.BLOCK, key, factory.apply(color, BlockBehaviour.Properties.ofFullCopy(copyFrom).setId(key)));
  }

  private static <T extends BannerBlockEntity> BlockEntityType<T> registerType(String name, Map<DyeColor, Block> blocks, BlockEntityType.BlockEntitySupplier<T> factory) {
    return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id(name), new BlockEntityType<>(factory, java.util.Set.copyOf(blocks.values())));
  }

  @Override
  public void onInitialize() {
  }
}
