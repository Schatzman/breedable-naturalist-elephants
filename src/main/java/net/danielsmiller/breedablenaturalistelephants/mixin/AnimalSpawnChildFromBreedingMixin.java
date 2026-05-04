package net.danielsmiller.breedablenaturalistelephants.mixin;

import com.starfish_studios.naturalist.common.entity.Elephant;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.animal.Animal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(Animal.class)
public class AnimalSpawnChildFromBreedingMixin {

	@ModifyConstant(method = "spawnChildFromBreeding", constant = @Constant(intValue = -24000))
	private int breedableNaturalist$elephantCalfAge(int original, ServerLevel level, Animal partner) {
		if ((Object) this instanceof Elephant && partner instanceof Elephant) {
			return -72000;
		}
		return original;
	}
}
