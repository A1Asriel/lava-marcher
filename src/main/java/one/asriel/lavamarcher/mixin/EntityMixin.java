package one.asriel.lavamarcher.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import one.asriel.lavamarcher.LavaMarcher;

@Mixin(Entity.class)
public class EntityMixin {
	@Inject(at = @At("HEAD"), method = "Lnet/minecraft/world/entity/Entity;updateSwimming()V", cancellable = true)
	private void updateSwimming(CallbackInfo ci) {
		Entity self = (Entity)(Object)this;
		EntityAccessor accessor = (EntityAccessor)self;
		float lavaWalker = LavaMarcher.getLavaWalker(self);
		if (lavaWalker > 0.0F) {
			if (self.isSwimming()) {
				self.setSwimming(
					self.isSprinting() &&
					(
						accessor.lavamarcher$getFluidInteraction().isInFluid(FluidTags.LAVA) ||
						self.isInWater()
					) && !self.isPassenger()
				);
			} else {
				self.setSwimming(
					self.isSprinting() && (
						self.isEyeInFluid(FluidTags.LAVA) && self.isInLava() ||
						self.isUnderWater()
					) &&
					!self.isPassenger() && (
						self.level().getFluidState(accessor.lavamarcher$BlockPosition()).is(FluidTags.LAVA) ||
						self.level().getFluidState(accessor.lavamarcher$BlockPosition()).is(FluidTags.WATER)
					));
			}
			ci.cancel();
		}
	}

	@Inject(at = @At("HEAD"), method = "updateFluidInteraction", cancellable = true)
	private void updateFluidInteraction(CallbackInfoReturnable<Boolean> cir) {
		Entity self = (Entity)(Object)this;
		EntityAccessor accessor = (EntityAccessor)self;
		float lavaWalker = LavaMarcher.getLavaWalker(self);  // <- Exception occurs here
		if (lavaWalker > 0.0F) {
			accessor.lavamarcher$getFluidInteraction().update(self, !self.isPushedByFluid());
			boolean realInWater = accessor.lavamarcher$getFluidInteraction().isInFluid(FluidTags.WATER);
			boolean inWater = realInWater || accessor.lavamarcher$getFluidInteraction().isInFluid(FluidTags.LAVA);
			if (inWater) {
				self.resetFallDistance();
				// if (!accessor.lavamarcher$getWasTouchingWater() && !accessor.lavamarcher$getFirstTick()) {
				if (!accessor.lavamarcher$getWasTouchingWater() && !accessor.lavamarcher$getFirstTick() && realInWater) {
					accessor.lavamarcher$doWaterSplashEffect();
				}
			}

			accessor.lavamarcher$setWasTouchingWater(inWater);
			if (self.isPushedByFluid()) {
				if (inWater) {
					accessor.lavamarcher$getFluidInteraction().applyCurrentTo(FluidTags.WATER, self, 0.014);
				}
			}

			cir.setReturnValue(inWater);
		}
	}
}
