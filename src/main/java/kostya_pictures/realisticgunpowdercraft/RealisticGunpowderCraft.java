package kostya_pictures.realisticgunpowdercraft;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class RealisticGunpowderCraft implements ModInitializer {
	public static final String MOD_ID = "realistic-gunpowder-craft";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final Item POTASSIUM_NITRATE = ModItems.register("potassium_nitrate", Item::new, new Item.Properties());

	public static final Consumable SALTPETER_BASE_CONSUMABLE_COMPONENT = Consumables.defaultFood()
			.consumeSeconds(4)
			.onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.POISON, 60 * 20, 0), 1.0f))
			.onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.NAUSEA, 40 * 20, 0), 1.0f))
			.onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 30 * 20, 1), 0.9f))
			.build();
	public static final FoodProperties SALTPETER_BASE_FOOD_COMPONENT = new FoodProperties.Builder()
			.saturationModifier(0)
			.nutrition(3)
			.build();
	public static final Item SALTPETER_BASE = ModItems.register("saltpeter_base", Item::new, new Item.Properties().food(SALTPETER_BASE_FOOD_COMPONENT, SALTPETER_BASE_CONSUMABLE_COMPONENT));


	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
				.register((creativeTab) -> creativeTab.accept(POTASSIUM_NITRATE));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
				.register((creativeTab) -> creativeTab.accept(SALTPETER_BASE));
	}
}