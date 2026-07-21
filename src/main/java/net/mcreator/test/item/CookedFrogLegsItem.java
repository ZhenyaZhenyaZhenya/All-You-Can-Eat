package net.mcreator.test.item;

public class CookedFrogLegsItem extends Item {
	public CookedFrogLegsItem(Item.Properties properties) {
		super(properties.food((new FoodProperties.Builder()).nutrition(5).saturationModifier(6f).build()));
	}
}