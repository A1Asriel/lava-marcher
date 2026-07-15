package one.asriel.lavamarcher.mixin;

import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.phys.Vec3;
import one.asriel.lavamarcher.LavaMarcher;
import one.asriel.lavamarcher.LavaMarcherAttributes;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
	@Inject(at = @At("HEAD"), method = "travelInWater(Lnet/minecraft/world/phys/Vec3;DZD)V", cancellable = true)
	private void travelInWater(final Vec3 input, final double baseGravity, final boolean isFalling, final double oldY, CallbackInfo info) {
		LivingEntity self = (LivingEntity)(Object)this;
		EntityAccessor entityAccessor = (EntityAccessor)self;
		float lavaWalker = LavaMarcher.getLavaWalker(self);
		if (lavaWalker > 0.0F && entityAccessor.lavamarcher$getFluidInteraction().isInFluid(FluidTags.LAVA)) {
			lavaWalker = Math.max(0.0F, lavaWalker-0.33333334F);
			float slowDown = self.isSprinting() ? 0.9F : 0.8F;
			float speed = 0.02F;
			if (!self.onGround()) {
				lavaWalker *= 0.5F;
			}

			if (lavaWalker > 0.0F) {
				slowDown += (0.54600006F - slowDown) * lavaWalker;
				speed += (self.getSpeed() - speed) * lavaWalker;
			}

			self.moveRelative(speed, input);
			self.move(MoverType.SELF, self.getDeltaMovement());
			Vec3 ladderMovement = self.getDeltaMovement();
			if (self.horizontalCollision && self.onClimbable()) {
				ladderMovement = new Vec3(ladderMovement.x, 0.2, ladderMovement.z);
			}

			ladderMovement = ladderMovement.multiply((double)slowDown, (double)0.8F, (double)slowDown);
			self.setDeltaMovement(self.getFluidFallingAdjustedMovement(baseGravity, isFalling, ladderMovement));

			// self.jumpOutOfFluid(oldY);
			Vec3 movement = self.getDeltaMovement();
			if (self.horizontalCollision && self.isFree(movement.x, movement.y + (double)0.6F - self.getY() + oldY, movement.z)) {
				self.setDeltaMovement(movement.x, (double)0.3F, movement.z);
			}
			info.cancel();
		}
	}

	@ModifyReturnValue(at = @At("RETURN"), method = "Lnet/minecraft/world/entity/LivingEntity;createLivingAttributes()Lnet/minecraft/world/entity/ai/attributes/AttributeSupplier$Builder;")
	private static AttributeSupplier.Builder createLivingAttributes(AttributeSupplier.Builder original) {
		return original.add(LavaMarcherAttributes.LAVA_MOVEMENT_EFFICIENCY);
	}
}