package net.danielsmiller.breedablenaturalistelephants;

import com.starfish_studios.naturalist.core.registry.NaturalistItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BreedableNaturalistElephants implements ModInitializer {

	public static final String MOD_ID = "breedable-naturalist-elephants";
	private static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	private static final ResourceLocation NATURALIST_ELEPHANT_ID = new ResourceLocation("naturalist", "elephant");

	@Override
	public void onInitialize() {
		var naturalistMeat = NaturalistItems.VENISON.get();
		LOGGER.info("Resolved Naturalist adult elephant bonus meat item as {}", BuiltInRegistries.ITEM.getKey(naturalistMeat));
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
			int naturalistMeatCount = 8 + random.nextInt(8);
			animal.spawnAtLocation(new ItemStack(Items.BONE_BLOCK, boneBlocks));
			animal.spawnAtLocation(new ItemStack(Items.LEATHER, leather));
			if (naturalistMeat != Items.AIR) {
				animal.spawnAtLocation(new ItemStack(naturalistMeat, naturalistMeatCount));
				LOGGER.info("Spawned adult elephant bonus drops: {} bone blocks, {} leather, {} {}",
						boneBlocks, leather, naturalistMeatCount, BuiltInRegistries.ITEM.getKey(naturalistMeat));
			} else {
				LOGGER.warn("Skipped adult elephant Naturalist meat bonus drop because the configured item resolved to AIR");
			}
		});
	}
}
