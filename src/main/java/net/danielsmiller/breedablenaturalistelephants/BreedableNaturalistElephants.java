package net.danielsmiller.breedablenaturalistelephants;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class BreedableNaturalistElephants implements ModInitializer {

	public static final String MOD_ID = "breedable-naturalist-elephants";
	private static final ResourceLocation NATURALIST_ELEPHANT_ID = new ResourceLocation("naturalist", "elephant");

	@Override
	public void onInitialize() {
		ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
			if (!(entity.level() instanceof ServerLevel)) {
				return;
			}
			if (!BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).equals(NATURALIST_ELEPHANT_ID)) {
				return;
			}
			if (!(entity instanceof Animal animal) || animal.isBaby()) {
				return;
			}
			var random = animal.getRandom();
			int boneBlocks = 3 + random.nextInt(6);
			int leather = 5 + random.nextInt(6);
			int bushmeatCount = 8 + random.nextInt(8);
			var bushmeat = BuiltInRegistries.ITEM.get(new ResourceLocation("naturalist", "bushmeat"));
			animal.spawnAtLocation(new ItemStack(Items.BONE_BLOCK, boneBlocks));
			animal.spawnAtLocation(new ItemStack(Items.LEATHER, leather));
			if (bushmeat != Items.AIR) {
				animal.spawnAtLocation(new ItemStack(bushmeat, bushmeatCount));
			}
		});
	}
}
