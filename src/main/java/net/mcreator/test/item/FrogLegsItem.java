package net.mcreator.test.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;

public class FrogLegsItem extends Item {
	public FrogLegsItem(Item.Properties properties) {
		super(properties.food((new FoodProperties.Builder()).nutrition(3).saturationModifier(1.8f).build()));
	}
}