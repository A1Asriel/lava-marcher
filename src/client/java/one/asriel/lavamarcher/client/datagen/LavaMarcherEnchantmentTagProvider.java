package one.asriel.lavamarcher.client.datagen;

import java.util.concurrent.CompletableFuture;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.enchantment.Enchantment;
import one.asriel.lavamarcher.enchantment.LavaMarcherEnchantments;

public class LavaMarcherEnchantmentTagProvider extends FabricTagsProvider<Enchantment> {
	public LavaMarcherEnchantmentTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, Registries.ENCHANTMENT, registriesFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider wrapperLookup) {
		builder(EnchantmentTags.NON_TREASURE).add(LavaMarcherEnchantments.LAVA_MARCHER);
		builder(EnchantmentTags.BOOTS_EXCLUSIVE).add(LavaMarcherEnchantments.LAVA_MARCHER);
	}
}
