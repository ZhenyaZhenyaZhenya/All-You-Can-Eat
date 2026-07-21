/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.test.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.Item;

import net.mcreator.test.item.PixieDustItem;
import net.mcreator.test.item.MortrarAndPestleItemItem;
import net.mcreator.test.item.FrogLegsItem;
import net.mcreator.test.item.CookedFrogLegsItem;
import net.mcreator.test.item.AllayWingsItemItem;
import net.mcreator.test.TestMod;

import java.util.function.Function;

public class TestModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(TestMod.MODID);
	public static final DeferredItem<Item> PIXIE_DUST;
	public static final DeferredItem<Item> ALLAY_WINGS_ITEM;
	public static final DeferredItem<Item> MORTRAR_AND_PESTLE_ITEM;
	public static final DeferredItem<Item> COOKED_FROG_LEGS;
	public static final DeferredItem<Item> FROG_LEGS;
	static {
		PIXIE_DUST = register("pixie_dust", PixieDustItem::new);
		ALLAY_WINGS_ITEM = register("allay_wings_item", AllayWingsItemItem::new);
		MORTRAR_AND_PESTLE_ITEM = register("mortrar_and_pestle_item", MortrarAndPestleItemItem::new);
		COOKED_FROG_LEGS = register("cooked_frog_legs", CookedFrogLegsItem::new);
		FROG_LEGS = register("frog_legs", FrogLegsItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, new Item.Properties());
	}
}