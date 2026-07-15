package one.asriel.lavamarcher.compat;

import com.tiviacz.travelersbackpack.common.BackpackAbilities;
import com.tiviacz.travelersbackpack.init.ModItems;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import one.asriel.lavamarcher.LavaMarcher;

public class LavaMarcherBackpackCompat {
	public static boolean IsWearingMagmaBackpack(LivingEntity entity) throws Exception {
		if (LavaMarcher.magmaBackpackGamerule)
			if (entity instanceof Player player)
				return BackpackAbilities.ABILITIES.checkBackpack(player, ModItems.MAGMA_CUBE_TRAVELERS_BACKPACK);
		return false;
		// return TrinketsApi.getAttachment(entity).isEquipped(ModItems.MAGMA_CUBE_TRAVELERS_BACKPACK);
	}
}
