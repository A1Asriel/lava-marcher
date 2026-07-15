package one.asriel.lavamarcher.client.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.client.player.LocalPlayer;
import one.asriel.lavamarcher.LavaMarcher;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin {
	@Inject(at = @At("HEAD"), method = "shouldStopSwimSprinting", cancellable = true)
	private void shouldStopSwimSprinting(CallbackInfoReturnable<Boolean> cir) {
		LocalPlayer self = (LocalPlayer)(Object)this;
		LocalPlayerAccessor accessor = (LocalPlayerAccessor)self;
		float lavaWalker = LavaMarcher.getLavaWalker(self);
		if (lavaWalker > 0.0F)
			cir.setReturnValue(!accessor.lavamarcher$isSprintingPossible(true) || (!self.isInWater() && !self.isInLava()) || !self.input.hasForwardImpulse() && !self.onGround() && !self.input.keyPresses.shift());
	}
}
