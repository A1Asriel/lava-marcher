package one.asriel.lavamarcher;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import one.asriel.lavamarcher.compat.LavaMarcherBackpackCompat;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LavaMarcher implements ModInitializer {
	public static final String MOD_ID = "lava-marcher";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static boolean backpacksLoaded = false;
	public static Set<UUID> ignoredEntities = new HashSet<UUID>();
	public static GameRule<Boolean> MAGMA_BACKPACK_AWARENESS_BOOLEAN_GAMERULE;
	public static boolean magmaBackpackGamerule = false;

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
		FabricLoader fabricLoader = FabricLoader.getInstance();
		backpacksLoaded = fabricLoader.isModLoaded("travelersbackpack");
		if (backpacksLoaded) {
			MAGMA_BACKPACK_AWARENESS_BOOLEAN_GAMERULE = GameRuleBuilder
				.forBoolean(true) // Default value declaration
				.category(GameRuleCategory.PLAYER)
				.buildAndRegister(id("magma_backpack_awareness"));
			ServerTickEvents.END_LEVEL_TICK.register(serverLevel -> {
				magmaBackpackGamerule = serverLevel.getGameRules().get(MAGMA_BACKPACK_AWARENESS_BOOLEAN_GAMERULE);
				if (serverLevel.getServer().getTickCount() % 1200 == 0)
					ignoredEntities.clear();
			});
		}

		LavaMarcherAttributes.initialize();
		LOGGER.info("[LavaMarcher] Ready");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	public static float getLavaWalker(Entity entity) {
		// if (ignoredEntities.contains(entity.getUUID()))
		// 	return 0.0F;
		try {
			if (entity instanceof LivingEntity livingEntity) {
				if (
					!LavaMarcher.backpacksLoaded ||
					!LavaMarcherBackpackCompat.IsWearingMagmaBackpack(livingEntity) ||
					(livingEntity.getEffect(MobEffects.FIRE_RESISTANCE) != null && livingEntity.getEffect(MobEffects.FIRE_RESISTANCE).getDuration() > (16*20))
				) {
					return (float)livingEntity.getAttributeValue(LavaMarcherAttributes.LAVA_MOVEMENT_EFFICIENCY);
				}
			}
		} catch (Exception e) {
			// TODO: add missing attribute
			LOGGER.warn("[LavaMarcher] Entity does not have the 'lava_movement_efficiency' attribute. Ignoring for now");
			// LOGGER.error(e.toString());
			// List<String> list = Stream.of(e.getStackTrace())
			// 	.map(StackTraceElement::toString)
			// 	.toList();
			// LOGGER.error(String.join("\n", list));
			ignoredEntities.add(entity.getUUID());
		}
		return 0.0F;
	}
}
