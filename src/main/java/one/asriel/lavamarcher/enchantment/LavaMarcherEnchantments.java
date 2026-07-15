package one.asriel.lavamarcher.enchantment;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;
import one.asriel.lavamarcher.LavaMarcher;

public class LavaMarcherEnchantments {
	private static ResourceKey<Enchantment> key(String path) {
		Identifier id = LavaMarcher.id(path);
		return ResourceKey.create(Registries.ENCHANTMENT, id);
	}
	public static final ResourceKey<Enchantment> LAVA_MARCHER = key("lava_marcher");
}
