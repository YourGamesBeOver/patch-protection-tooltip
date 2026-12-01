package com.patchprotectiontooltip;

import com.patchprotectiontooltip.PaymentItem.Container;
import net.runelite.api.gameval.ItemID;

/**
 * Every item a farmer accepts as payment.
 *
 * Only the regular bucket of compost is listed as a compost payment: the OSRS Wiki says payments must be
 * in the exact form requested, and its "Seeds" page names plain "Compost" only.
 */
final class PaymentItems
{
	static final PaymentItem COMPOST = PaymentItem.of("bucket of compost", "buckets of compost", ItemID.BUCKET_COMPOST);

	static final PaymentItem POTATO_SACK = PaymentItem.container(Container.SACK, "potatoes",
		new int[]{
			ItemID.SACK_POTATO_1, ItemID.SACK_POTATO_2, ItemID.SACK_POTATO_3, ItemID.SACK_POTATO_4,
			ItemID.SACK_POTATO_5, ItemID.SACK_POTATO_6, ItemID.SACK_POTATO_7, ItemID.SACK_POTATO_8,
			ItemID.SACK_POTATO_9, ItemID.SACK_POTATO_10},
		ItemID.POTATO);
	static final PaymentItem ONION_SACK = PaymentItem.container(Container.SACK, "onions",
		new int[]{
			ItemID.SACK_ONION_1, ItemID.SACK_ONION_2, ItemID.SACK_ONION_3, ItemID.SACK_ONION_4,
			ItemID.SACK_ONION_5, ItemID.SACK_ONION_6, ItemID.SACK_ONION_7, ItemID.SACK_ONION_8,
			ItemID.SACK_ONION_9, ItemID.SACK_ONION_10},
		ItemID.ONION);
	// Cabbages from Draynor Manor cannot be put in a sack, so only the regular cabbage is loose produce
	static final PaymentItem CABBAGE_SACK = PaymentItem.container(Container.SACK, "cabbages",
		new int[]{
			ItemID.SACK_CABBAGE_1, ItemID.SACK_CABBAGE_2, ItemID.SACK_CABBAGE_3, ItemID.SACK_CABBAGE_4,
			ItemID.SACK_CABBAGE_5, ItemID.SACK_CABBAGE_6, ItemID.SACK_CABBAGE_7, ItemID.SACK_CABBAGE_8,
			ItemID.SACK_CABBAGE_9, ItemID.SACK_CABBAGE_10},
		ItemID.CABBAGE);

	// Baskets of apples are filled with cooking apples
	static final PaymentItem APPLE_BASKET = PaymentItem.container(Container.BASKET, "apples",
		new int[]{
			ItemID.BASKET_APPLE_1, ItemID.BASKET_APPLE_2, ItemID.BASKET_APPLE_3,
			ItemID.BASKET_APPLE_4, ItemID.BASKET_APPLE_5},
		ItemID.COOKING_APPLE);
	static final PaymentItem ORANGE_BASKET = PaymentItem.container(Container.BASKET, "oranges",
		new int[]{
			ItemID.BASKET_ORANGE_1, ItemID.BASKET_ORANGE_2, ItemID.BASKET_ORANGE_3,
			ItemID.BASKET_ORANGE_4, ItemID.BASKET_ORANGE_5},
		ItemID.ORANGE);
	static final PaymentItem STRAWBERRY_BASKET = PaymentItem.container(Container.BASKET, "strawberries",
		new int[]{
			ItemID.BASKET_STRAWBERRY_1, ItemID.BASKET_STRAWBERRY_2, ItemID.BASKET_STRAWBERRY_3,
			ItemID.BASKET_STRAWBERRY_4, ItemID.BASKET_STRAWBERRY_5},
		ItemID.STRAWBERRY);
	static final PaymentItem BANANA_BASKET = PaymentItem.container(Container.BASKET, "bananas",
		new int[]{
			ItemID.BASKET_BANANA_1, ItemID.BASKET_BANANA_2, ItemID.BASKET_BANANA_3,
			ItemID.BASKET_BANANA_4, ItemID.BASKET_BANANA_5},
		ItemID.BANANA);
	static final PaymentItem TOMATO_BASKET = PaymentItem.container(Container.BASKET, "tomatoes",
		new int[]{
			ItemID.BASKET_TOMATO_1, ItemID.BASKET_TOMATO_2, ItemID.BASKET_TOMATO_3,
			ItemID.BASKET_TOMATO_4, ItemID.BASKET_TOMATO_5},
		ItemID.TOMATO);

	static final PaymentItem JUTE_FIBRE = PaymentItem.of("jute fibre", "jute fibres", ItemID.JUTE_FIBRE);
	static final PaymentItem CURRY_LEAF = PaymentItem.of("curry leaf", "curry leaves", ItemID.CURRY_LEAF);
	static final PaymentItem JANGERBERRY = PaymentItem.of("jangerberry", "jangerberries", ItemID.JANGERBERRIES);
	static final PaymentItem MARIGOLD = PaymentItem.of("marigold", "marigolds", ItemID.MARIGOLD);
	static final PaymentItem NASTURTIUM = PaymentItem.of("nasturtium", "nasturtiums", ItemID.NASTURTIUM);
	static final PaymentItem BARLEY_MALT = PaymentItem.of("barley malt", "barley malts", ItemID.BARLEY_MALT);
	static final PaymentItem GRAIN = PaymentItem.uncountable("grain", ItemID.GRAIN);
	static final PaymentItem FLAX = PaymentItem.uncountable("flax", ItemID.FLAX);
	static final PaymentItem HEMP = PaymentItem.uncountable("hemp", ItemID.HEMP);
	static final PaymentItem WATERMELON = PaymentItem.of("watermelon", "watermelons", ItemID.WATERMELON);
	static final PaymentItem BITTERCAP_MUSHROOM = PaymentItem.of("bittercap mushroom", "bittercap mushrooms", ItemID.BITTERCAP_MUSHROOM);
	static final PaymentItem CACTUS_SPINE = PaymentItem.of("cactus spine", "cactus spines", ItemID.CACTUS_SPINE);
	static final PaymentItem COCONUT = PaymentItem.of("coconut", "coconuts", ItemID.COCONUT);
	static final PaymentItem SWEETCORN = PaymentItem.uncountable("sweetcorn", ItemID.SWEETCORN);
	static final PaymentItem PINEAPPLE = PaymentItem.of("pineapple", "pineapples", ItemID.PINEAPPLE);
	static final PaymentItem PAPAYA_FRUIT = PaymentItem.uncountable("papaya fruit", ItemID.PAPAYA);
	static final PaymentItem DRAGONFRUIT = PaymentItem.uncountable("dragonfruit", ItemID.DRAGONFRUIT);
	static final PaymentItem LIMPWURT_ROOT = PaymentItem.of("limpwurt root", "limpwurt roots", ItemID.LIMPWURT_ROOT);
	static final PaymentItem YANILLIAN_HOPS = PaymentItem.uncountable("yanillian hops", ItemID.YANILLIAN_HOPS);
	static final PaymentItem WHITE_BERRIES = PaymentItem.uncountable("white berries", ItemID.WHITE_BERRIES);
	static final PaymentItem POISON_IVY_BERRIES = PaymentItem.uncountable("poison ivy berries", ItemID.POISONIVY_BERRIES);
	static final PaymentItem POTATO_CACTUS = PaymentItem.of("potato cactus", "potato cacti", ItemID.CACTUS_POTATO);
	static final PaymentItem CADAVA_BERRIES = PaymentItem.uncountable("cadava berries", ItemID.CADAVABERRIES);
	static final PaymentItem SNAPE_GRASS = PaymentItem.uncountable("snape grass", ItemID.SNAPE_GRASS);
	static final PaymentItem NUMULITE = PaymentItem.uncountable("numulite", ItemID.FOSSIL_NUMULITE);
	static final PaymentItem GIANT_SEAWEED = PaymentItem.uncountable("giant seaweed", ItemID.GIANT_SEAWEED);
	static final PaymentItem ELKHORN_CORAL = PaymentItem.uncountable("elkhorn coral", ItemID.CORAL_ELKHORN);
	static final PaymentItem PILLAR_CORAL = PaymentItem.uncountable("pillar coral", ItemID.CORAL_PILLAR);

	static final PaymentItem MONKEY_NUT = PaymentItem.of("monkey nut", "monkey nuts", ItemID.MM_MONKEY_NUTS);
	static final PaymentItem MONKEY_BAR = PaymentItem.of("monkey bar", "monkey bars", ItemID.MM_MONKEY_BAR);
	static final PaymentItem GROUND_TOOTH = PaymentItem.of("ground tooth", "ground teeth", ItemID.LUNAR_GROUNDTOOTH);

	private PaymentItems()
	{
	}
}
