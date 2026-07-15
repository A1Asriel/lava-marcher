package one.asriel.lavamarcher.client.datagen;

import java.util.concurrent.CompletableFuture;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.item.enchantment.effects.EnchantmentAttributeEffect;
import one.asriel.lavamarcher.LavaMarcher;
import one.asriel.lavamarcher.LavaMarcherAttributes;
import one.asriel.lavamarcher.enchantment.LavaMarcherEnchantments;

public class LavaMarcherEnchantmentGenerator extends FabricDynamicRegistryProvider {
	public LavaMarcherEnchantmentGenerator(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	protected void configure(HolderLookup.Provider registries, Entries entries) {
		entries.addAll(registries.lookupOrThrow(Registries.ENCHANTMENT)); // Add all bootstrapped enchantments for the current mod id
	}

	@Override
	public String getName() {
		return "Enchantments";
	}

	private static void register(BootstrapContext<Enchantment> context, ResourceKey<Enchantment> key, Enchantment.Builder builder) {
		context.register(key, builder.build(key.identifier()));
	}

	public static void bootstrap(BootstrapContext<Enchantment> context) {
		HolderGetter<Item> items = context.lookup(Registries.ITEM);
		HolderGetter<Enchantment> enchantments = context.lookup(Registries.ENCHANTMENT);

		register(context, LavaMarcherEnchantments.LAVA_MARCHER,
			Enchantment.enchantment(
				Enchantment.definition(
					items.getOrThrow(ItemTags.FOOT_ARMOR_ENCHANTABLE), // The items this enchantment can be applied to
					2, // The weight / probability of our enchantment being available in the enchanting table
					4, // The max level of the enchantment
					Enchantment.dynamicCost(10, 10), // The base minimum cost of the enchantment, and the additional cost for every level
					Enchantment.dynamicCost(25, 10), // Same as the other dynamic cost, but for the maximum instead
					4, // The cost to apply the enchantment in an anvil, in levels
					EquipmentSlotGroup.FEET // The slot types in which this enchantment will be able to apply its effects
				)
			)
			// .exclusiveWith(
			// 	HolderSet.direct(
			// 		enchantments.getOrThrow(Enchantments.DEPTH_STRIDER),
			// 		enchantments.getOrThrow(Enchantments.FROST_WALKER)
			// 	)
			// )
			.exclusiveWith(
				enchantments.getOrThrow(EnchantmentTags.BOOTS_EXCLUSIVE)
			)
			.withEffect(
				EnchantmentEffectComponents.ATTRIBUTES,
				new EnchantmentAttributeEffect(
					LavaMarcher.id("lava_movement_efficiency"),
					LavaMarcherAttributes.LAVA_MOVEMENT_EFFICIENCY,
					LevelBasedValue.perLevel(0.33333334F),
					Operation.ADD_VALUE
				)
			)
		);
	}
}
