package net.anweisen.bannerseverywhere;

import net.anweisen.bannerseverywhere.block.OrientedBannerBlock;
import net.anweisen.bannerseverywhere.hanging.HangingBannerBlock;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.EnumMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class BannersEverywhereMod implements ModInitializer {

  public static final String MOD_ID = "bannerseverywhere";

  public enum Type {SIDEWAYS, SIDE, HANGING}

  private static final Map<Type, Map<DyeColor, Block>> BLOCKS = new EnumMap<>(Type.class);
  private static final Map<Type, BlockEntityType<ModBannerBlockEntity>> TYPES = new EnumMap<>(Type.class);

  static {
    for (Type type : Type.values()) {
      Map<DyeColor, Block> blocks = new EnumMap<>(DyeColor.class);
      for (DyeColor color : DyeColor.values()) {
        String name = color.getName() + "_" + type.name().toLowerCase() + "_banner";
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, id(name));
        Block vanilla = type == Type.HANGING ? Blocks.BANNER.pick(color) : Blocks.WALL_BANNER.pick(color);
        BlockBehaviour.Properties settings = BlockBehaviour.Properties.ofFullCopy(vanilla).setId(key);
        Block block = type == Type.HANGING
          ? new HangingBannerBlock(color, settings, () -> TYPES.get(type))
          : new OrientedBannerBlock(color, settings, () -> TYPES.get(type));
        blocks.put(color, Registry.register(BuiltInRegistries.BLOCK, key, block));
      }
      BLOCKS.put(type, blocks);
      Set<Block> all = new HashSet<>(blocks.values());
      TYPES.put(type, Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id(type.name().toLowerCase() + "_banner"),
        new BlockEntityType<>(ModBannerBlockEntity::new, all)));
    }
  }

  public static Block getBannerBlock(Type type, DyeColor color) {
    return BLOCKS.get(type).get(color);
  }

  public static Type typeOf(Block block) {
    for (Type type : Type.values())
      if (BLOCKS.get(type).containsValue(block)) return type;
    throw new IllegalArgumentException("Not a Banners Everywhere block: " + block);
  }

  public static BlockEntityType<ModBannerBlockEntity> getBannerType(Type type) {
    return TYPES.get(type);
  }

  private static Identifier id(String path) {
    return Identifier.fromNamespaceAndPath(MOD_ID, path);
  }

  @Override
  public void onInitialize() {
  }
}
