package net.danielsmiller.breedablenaturalistelephants.mixin;

import com.starfish_studios.naturalist.common.entity.Elephant;
import net.minecraft.world.entity.AgeableMob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AgeableMob.class)
public class AgeableMobElephantBabyMixin {

	/**
	 * Breeding calls {@code setBaby(true)}, which sets age to {@code -24000}. Naturalist elephant calves need {@code -72000}.
	 */
	@Inject(method = "setBaby", at = @At("HEAD"), cancellable = true)
	private void breedableNaturalist$longerElephantCalf(boolean baby, CallbackInfo ci) {
		if (baby && (Object) this instanceof Elephant) {
			((AgeableMob) (Object) this).setAge(-72000);
			ci.cancel();
		}
	}
}
