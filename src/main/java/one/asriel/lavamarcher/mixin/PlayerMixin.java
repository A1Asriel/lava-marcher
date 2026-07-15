package one.asriel.lavamarcher.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.player.Player;
import one.asriel.lavamarcher.LavaMarcher;

@Mixin(Player.class)
public class PlayerMixin {
	@Inject(at = @At("HEAD") , method = "updateIsUnderwater", cancellable = true)
	private void updateIsUnderwater(CallbackInfoReturnable<Boolean> cir) {
		Player self = (Player)(Object)this;
		PlayerAccessor accessor = (PlayerAccessor)self;
		float lavaWalker = LavaMarcher.getLavaWalker(self);
		if (lavaWalker > 0.0F) {
			boolean wasUnderwater = self.isEyeInFluid(FluidTags.WATER) || self.isEyeInFluid(FluidTags.LAVA);
			accessor.lavamarcher$setWasUnderwater(wasUnderwater);
			cir.setReturnValue(wasUnderwater);
		}
	}
}
