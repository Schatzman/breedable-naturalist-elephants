package net.danielsmiller.breedablenaturalistelephants.mixin;

import com.starfish_studios.naturalist.common.entity.Elephant;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Elephant.class)
public abstract class ElephantMixin {

	@Inject(method = "registerGoals", at = @At("TAIL"))
	private void breedableNaturalist$addMelonTempt(CallbackInfo ci) {
		Elephant self = (Elephant) (Object) this;
		Mob mob = self;
		((MobGoalSelectorAccessor) mob).breedable_naturalist$goalSelector().addGoal(5, new BreedGoal(self, 1.0D));
		((MobGoalSelectorAccessor) mob).breedable_naturalist$goalSelector().addGoal(6,
				new TemptGoal(self, 1.1D, Ingredient.of(Items.MELON), false));
	}

	@ModifyConstant(method = "finalizeSpawn", constant = @Constant(intValue = -24000))
	private int breedableNaturalist$spawnedCalfAge(int original) {
		return -72000;
	}
}
