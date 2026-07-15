package one.asriel.lavamarcher.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityFluidInteraction;
import net.minecraft.world.level.Level;

@Mixin(Entity.class)
public interface EntityAccessor {
	@Accessor("blockPosition")
	BlockPos lavamarcher$BlockPosition();

	@Accessor("fluidInteraction")
	EntityFluidInteraction lavamarcher$getFluidInteraction();

	@Accessor("wasTouchingWater")
	boolean lavamarcher$getWasTouchingWater();

	@Accessor("firstTick")
	boolean lavamarcher$getFirstTick();

	@Invoker("doWaterSplashEffect")
	void lavamarcher$doWaterSplashEffect();

	@Accessor("wasTouchingWater")
	void lavamarcher$setWasTouchingWater(boolean wasTouchingWater);

	@Accessor("level")
	Level lavamarcher$getLevel();
}
