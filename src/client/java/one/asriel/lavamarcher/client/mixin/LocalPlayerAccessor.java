package one.asriel.lavamarcher.client.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.client.player.LocalPlayer;

@Mixin(LocalPlayer.class)
public interface LocalPlayerAccessor {
	@Invoker("isSprintingPossible")
	boolean lavamarcher$isSprintingPossible(boolean allowedInShallowWater);
}
