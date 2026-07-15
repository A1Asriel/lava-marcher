package one.asriel.lavamarcher;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;

public class LavaMarcherAttributes {
	private static Holder<Attribute> register(
		String name, double defaultValue, double minValue, double maxValue, boolean syncedWithClient
	) {
		Identifier identifier = LavaMarcher.id(name);
		Attribute entityAttribute = new RangedAttribute(
			identifier.toLanguageKey(),
			defaultValue,
			minValue,
			maxValue
		).setSyncable(syncedWithClient);

		return Registry.registerForHolder(BuiltInRegistries.ATTRIBUTE, identifier, entityAttribute);
	}

	public static final Holder<Attribute> LAVA_MOVEMENT_EFFICIENCY = register(
		"lava_movement_efficiency",
		0.0,
		0.0,
		1.33333334,
		true
	);

	public static void initialize() {
	}
}

