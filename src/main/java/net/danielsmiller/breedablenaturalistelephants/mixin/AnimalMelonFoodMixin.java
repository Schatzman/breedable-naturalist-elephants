package net.danielsmiller.breedablenaturalistelephants.mixin;

import com.starfish_studios.naturalist.common.entity.Elephant;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Animal.class)
public class AnimalMelonFoodMixin {

	@Inject(method = "isFood", at = @At("HEAD"), cancellable = true)
	private void breedableNaturalist$melonForElephants(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
		if ((Object) this instanceof Elephant && stack.is(Items.MELON)) {
			cir.setReturnValue(true);
		}
	}
}
