package com.patchprotectiontooltip;

import static com.patchprotectiontooltip.PaymentItems.APPLE_BASKET;
import static com.patchprotectiontooltip.PaymentItems.BANANA_BASKET;
import static com.patchprotectiontooltip.PaymentItems.BARLEY_MALT;
import static com.patchprotectiontooltip.PaymentItems.BITTERCAP_MUSHROOM;
import static com.patchprotectiontooltip.PaymentItems.CABBAGE_SACK;
import static com.patchprotectiontooltip.PaymentItems.CACTUS_SPINE;
import static com.patchprotectiontooltip.PaymentItems.CADAVA_BERRIES;
import static com.patchprotectiontooltip.PaymentItems.COCONUT;
import static com.patchprotectiontooltip.PaymentItems.COMPOST;
import static com.patchprotectiontooltip.PaymentItems.CURRY_LEAF;
import static com.patchprotectiontooltip.PaymentItems.DRAGONFRUIT;
import static com.patchprotectiontooltip.PaymentItems.ELKHORN_CORAL;
import static com.patchprotectiontooltip.PaymentItems.FLAX;
import static com.patchprotectiontooltip.PaymentItems.GIANT_SEAWEED;
import static com.patchprotectiontooltip.PaymentItems.GRAIN;
import static com.patchprotectiontooltip.PaymentItems.GROUND_TOOTH;
import static com.patchprotectiontooltip.PaymentItems.HEMP;
import static com.patchprotectiontooltip.PaymentItems.JANGERBERRY;
import static com.patchprotectiontooltip.PaymentItems.JUTE_FIBRE;
import static com.patchprotectiontooltip.PaymentItems.LIMPWURT_ROOT;
import static com.patchprotectiontooltip.PaymentItems.MARIGOLD;
import static com.patchprotectiontooltip.PaymentItems.MONKEY_BAR;
import static com.patchprotectiontooltip.PaymentItems.MONKEY_NUT;
import static com.patchprotectiontooltip.PaymentItems.NASTURTIUM;
import static com.patchprotectiontooltip.PaymentItems.NUMULITE;
import static com.patchprotectiontooltip.PaymentItems.ONION_SACK;
import static com.patchprotectiontooltip.PaymentItems.ORANGE_BASKET;
import static com.patchprotectiontooltip.PaymentItems.PAPAYA_FRUIT;
import static com.patchprotectiontooltip.PaymentItems.PILLAR_CORAL;
import static com.patchprotectiontooltip.PaymentItems.PINEAPPLE;
import static com.patchprotectiontooltip.PaymentItems.POISON_IVY_BERRIES;
import static com.patchprotectiontooltip.PaymentItems.POTATO_CACTUS;
import static com.patchprotectiontooltip.PaymentItems.POTATO_SACK;
import static com.patchprotectiontooltip.PaymentItems.SNAPE_GRASS;
import static com.patchprotectiontooltip.PaymentItems.STRAWBERRY_BASKET;
import static com.patchprotectiontooltip.PaymentItems.SWEETCORN;
import static com.patchprotectiontooltip.PaymentItems.TOMATO_BASKET;
import static com.patchprotectiontooltip.PaymentItems.WATERMELON;
import static com.patchprotectiontooltip.PaymentItems.WHITE_BERRIES;
import static com.patchprotectiontooltip.PaymentItems.YANILLIAN_HOPS;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.runelite.api.gameval.ItemID;

/**
 * The farming crops and how a farmer protects each of them, following the "Seeds" page of the
 * Old School RuneScape Wiki. Items that are noted or placeholders are not listed; callers are expected
 * to canonicalize the item id first.
 */
final class Crops
{
	static final List<Crop> ALL = Collections.unmodifiableList(build());

	private Crops()
	{
	}

	private static List<Crop> build()
	{
		List<Crop> crops = new ArrayList<>();

		// Allotments
		crops.add(Crop.paid("Potato", pay(2, COMPOST), ItemID.POTATO_SEED));
		crops.add(Crop.paid("Onion", pay(1, POTATO_SACK), ItemID.ONION_SEED));
		crops.add(Crop.paid("Cabbage", pay(1, ONION_SACK), ItemID.CABBAGE_SEED));
		crops.add(Crop.paid("Tomato", pay(2, CABBAGE_SACK), ItemID.TOMATO_SEED));
		crops.add(Crop.paid("Sweetcorn", pay(10, JUTE_FIBRE), ItemID.SWEETCORN_SEED));
		crops.add(Crop.paid("Strawberry", pay(1, APPLE_BASKET), ItemID.STRAWBERRY_SEED));
		crops.add(Crop.paid("Watermelon", pay(10, CURRY_LEAF), ItemID.WATERMELON_SEED));
		crops.add(Crop.paid("Snape grass", pay(5, JANGERBERRY), ItemID.SNAPE_GRASS_SEED));

		// Flowers cannot be protected
		crops.add(Crop.unprotectable("Flowers",
			ItemID.MARIGOLD_SEED,
			ItemID.ROSEMARY_SEED,
			ItemID.NASTURTIUM_SEED,
			ItemID.WOAD_SEED,
			ItemID.LIMPWURT_SEED,
			ItemID.WHITE_LILY_SEED));

		// Herbs cannot be protected (the gout tuber is the "seed" of goutweed)
		crops.add(Crop.unprotectable("Herbs",
			ItemID.GUAM_SEED,
			ItemID.MARRENTILL_SEED,
			ItemID.TARROMIN_SEED,
			ItemID.HARRALANDER_SEED,
			ItemID.VILLAGE_RARE_TUBER,
			ItemID.RANARR_SEED,
			ItemID.TOADFLAX_SEED,
			ItemID.IRIT_SEED,
			ItemID.AVANTOE_SEED,
			ItemID.KWUARM_SEED,
			ItemID.SNAPDRAGON_SEED,
			ItemID.HUASCA_SEED,
			ItemID.CADANTINE_SEED,
			ItemID.LANTADYME_SEED,
			ItemID.DWARF_WEED_SEED,
			ItemID.TORSTOL_SEED));

		// Hops and fibre crops
		crops.add(Crop.paid("Barley", pay(3, COMPOST), ItemID.BARLEY_SEED));
		crops.add(Crop.paid("Hammerstone hops", pay(1, MARIGOLD), ItemID.HAMMERSTONE_HOP_SEED));
		crops.add(Crop.paid("Asgarnian hops", pay(1, ONION_SACK), ItemID.ASGARNIAN_HOP_SEED));
		crops.add(Crop.paid("Jute", pay(6, BARLEY_MALT), ItemID.JUTE_SEED));
		crops.add(Crop.paid("Yanillian hops", pay(1, TOMATO_BASKET), ItemID.YANILLIAN_HOP_SEED));
		crops.add(Crop.paid("Flax", pay(6, GRAIN), ItemID.FLAX_SEED));
		crops.add(Crop.paid("Krandorian hops", pay(3, CABBAGE_SACK), ItemID.KRANDORIAN_HOP_SEED));
		crops.add(Crop.paid("Wildblood hops", pay(1, NASTURTIUM), ItemID.WILDBLOOD_HOP_SEED));
		crops.add(Crop.paid("Hemp", pay(6, FLAX), ItemID.HEMP_SEED));
		crops.add(Crop.paid("Cotton", pay(6, HEMP), ItemID.COTTON_SEED));

		// Bushes
		crops.add(Crop.paid("Redberry bush", pay(4, CABBAGE_SACK), ItemID.REDBERRY_BUSH_SEED));
		crops.add(Crop.paid("Cadavaberry bush", pay(3, TOMATO_BASKET), ItemID.CADAVABERRY_BUSH_SEED));
		crops.add(Crop.paid("Dwellberry bush", pay(3, STRAWBERRY_BASKET), ItemID.DWELLBERRY_BUSH_SEED));
		crops.add(Crop.paid("Jangerberry bush", pay(6, WATERMELON), ItemID.JANGERBERRY_BUSH_SEED));
		crops.add(Crop.paid("Whiteberry bush", pay(8, BITTERCAP_MUSHROOM), ItemID.WHITEBERRY_BUSH_SEED));
		crops.add(Crop.immune("Poison ivy bush", ItemID.POISONIVY_BUSH_SEED));

		// Trees: seed, seedling, watered seedling, sapling
		crops.add(tree("Oak tree", pay(1, TOMATO_BASKET),
			ItemID.ACORN, ItemID.PLANTPOT_ACORN, ItemID.PLANTPOT_ACORN_WATERED, ItemID.PLANTPOT_OAK_SAPLING));
		crops.add(tree("Willow tree", pay(1, APPLE_BASKET),
			ItemID.WILLOW_SEED, ItemID.PLANTPOT_WILLOW_SEED, ItemID.PLANTPOT_WILLOW_SEED_WATERED, ItemID.PLANTPOT_WILLOW_SAPLING));
		crops.add(tree("Maple tree", pay(1, ORANGE_BASKET),
			ItemID.MAPLE_SEED, ItemID.PLANTPOT_MAPLE_SEED, ItemID.PLANTPOT_MAPLE_SEED_WATERED, ItemID.PLANTPOT_MAPLE_SAPLING));
		crops.add(tree("Yew tree", pay(10, CACTUS_SPINE),
			ItemID.YEW_SEED, ItemID.PLANTPOT_YEW_SEED, ItemID.PLANTPOT_YEW_SEED_WATERED, ItemID.PLANTPOT_YEW_SAPLING));
		crops.add(tree("Magic tree", pay(25, COCONUT),
			ItemID.MAGIC_TREE_SEED, ItemID.PLANTPOT_MAGIC_TREE_SEED, ItemID.PLANTPOT_MAGIC_TREE_SEED_WATERED, ItemID.PLANTPOT_MAGIC_TREE_SAPLING));

		// Fruit trees
		crops.add(tree("Apple tree", pay(9, SWEETCORN),
			ItemID.APPLE_TREE_SEED, ItemID.PLANTPOT_APPLE_SEED, ItemID.PLANTPOT_APPLE_SEED_WATERED, ItemID.PLANTPOT_APPLE_SAPLING));
		crops.add(tree("Banana tree", pay(4, APPLE_BASKET),
			ItemID.BANANA_TREE_SEED, ItemID.PLANTPOT_BANANA_SEED, ItemID.PLANTPOT_BANANA_SEED_WATERED, ItemID.PLANTPOT_BANANA_SAPLING));
		crops.add(tree("Orange tree", pay(3, STRAWBERRY_BASKET),
			ItemID.ORANGE_TREE_SEED, ItemID.PLANTPOT_ORANGE_SEED, ItemID.PLANTPOT_ORANGE_SEED_WATERED, ItemID.PLANTPOT_ORANGE_SAPLING));
		crops.add(tree("Curry tree", pay(5, BANANA_BASKET),
			ItemID.CURRY_TREE_SEED, ItemID.PLANTPOT_CURRY_SEED, ItemID.PLANTPOT_CURRY_SEED_WATERED, ItemID.PLANTPOT_CURRY_SAPLING));
		crops.add(tree("Pineapple tree", pay(10, WATERMELON),
			ItemID.PINEAPPLE_TREE_SEED, ItemID.PLANTPOT_PINEAPPLE_SEED, ItemID.PLANTPOT_PINEAPPLE_SEED_WATERED, ItemID.PLANTPOT_PINEAPPLE_SAPLING));
		crops.add(tree("Papaya tree", pay(10, PINEAPPLE),
			ItemID.PAPAYA_TREE_SEED, ItemID.PLANTPOT_PAPAYA_SEED, ItemID.PLANTPOT_PAPAYA_SEED_WATERED, ItemID.PLANTPOT_PAPAYA_SAPLING));
		crops.add(tree("Palm tree", pay(15, PAPAYA_FRUIT),
			ItemID.PALM_TREE_SEED, ItemID.PLANTPOT_PALM_SEED, ItemID.PLANTPOT_PALM_SEED_WATERED, ItemID.PLANTPOT_PALM_SAPLING));
		crops.add(tree("Dragonfruit tree", pay(15, COCONUT),
			ItemID.DRAGONFRUIT_TREE_SEED, ItemID.PLANTPOT_DRAGONFRUIT_SEED, ItemID.PLANTPOT_DRAGONFRUIT_SEED_WATERED, ItemID.PLANTPOT_DRAGONFRUIT_SAPLING));

		// Hardwood and other special trees
		crops.add(tree("Teak tree", pay(15, LIMPWURT_ROOT),
			ItemID.TEAK_SEED, ItemID.PLANTPOT_TEAK_SEED, ItemID.PLANTPOT_TEAK_SEED_WATERED, ItemID.PLANTPOT_TEAK_SAPLING));
		crops.add(tree("Mahogany tree", pay(25, YANILLIAN_HOPS),
			ItemID.MAHOGANY_SEED, ItemID.PLANTPOT_MAHOGANY_SEED, ItemID.PLANTPOT_MAHOGANY_SEED_WATERED, ItemID.PLANTPOT_MAHOGANY_SAPLING));
		crops.add(tree("Camphor tree", pay(10, WHITE_BERRIES),
			ItemID.CAMPHOR_SEED, ItemID.PLANTPOT_CAMPHOR_SEED, ItemID.PLANTPOT_CAMPHOR_SEED_WATERED, ItemID.PLANTPOT_CAMPHOR_SAPLING));
		crops.add(tree("Ironwood tree", pay(10, CURRY_LEAF),
			ItemID.IRONWOOD_SEED, ItemID.PLANTPOT_IRONWOOD_SEED, ItemID.PLANTPOT_IRONWOOD_SEED_WATERED, ItemID.PLANTPOT_IRONWOOD_SAPLING));
		crops.add(tree("Rosewood tree", pay(8, DRAGONFRUIT),
			ItemID.ROSEWOOD_SEED, ItemID.PLANTPOT_ROSEWOOD_SEED, ItemID.PLANTPOT_ROSEWOOD_SEED_WATERED, ItemID.PLANTPOT_ROSEWOOD_SAPLING));
		crops.add(tree("Calquat tree", pay(8, POISON_IVY_BERRIES),
			ItemID.CALQUAT_TREE_SEED, ItemID.PLANTPOT_CALQUAT_SEED, ItemID.PLANTPOT_CALQUAT_SEED_WATERED, ItemID.PLANTPOT_CALQUAT_SAPLING));
		crops.add(Crop.immune("Crystal tree",
			ItemID.CRYSTAL_TREE_SEED,
			ItemID.PLANTPOT_CRYSTAL_TREE_SEED,
			ItemID.PLANTPOT_CRYSTAL_TREE_SEED_WATERED,
			ItemID.PLANTPOT_CRYSTAL_TREE_SAPLING));
		crops.add(tree("Spirit tree", pay(5, MONKEY_NUT).and(1, MONKEY_BAR).and(1, GROUND_TOOTH),
			ItemID.SPIRIT_TREE_SEED, ItemID.PLANTPOT_SPIRIT_TREE_SEED, ItemID.PLANTPOT_SPIRIT_TREE_SEED_WATERED, ItemID.PLANTPOT_SPIRIT_TREE_SAPLING));
		crops.add(tree("Celastrus tree", pay(8, POTATO_CACTUS),
			ItemID.CELASTRUS_TREE_SEED, ItemID.PLANTPOT_CELASTRUS_TREE_SEED, ItemID.PLANTPOT_CELASTRUS_TREE_SEED_WATERED, ItemID.PLANTPOT_CELASTRUS_TREE_SAPLING));
		crops.add(tree("Redwood tree", pay(6, DRAGONFRUIT),
			ItemID.REDWOOD_TREE_SEED, ItemID.PLANTPOT_REDWOOD_TREE_SEED, ItemID.PLANTPOT_REDWOOD_TREE_SEED_WATERED, ItemID.PLANTPOT_REDWOOD_TREE_SAPLING));

		// Cacti
		crops.add(Crop.paid("Cactus", pay(6, CADAVA_BERRIES), ItemID.CACTUS_SEED));
		crops.add(Crop.paid("Potato cactus", pay(8, SNAPE_GRASS), ItemID.POTATO_CACTUS_SEED));

		// Miscellaneous patches
		crops.add(Crop.paid("Giant seaweed", pay(200, NUMULITE), ItemID.SEAWEED_SEED));
		crops.add(Crop.free("Grape", ItemID.GRAPE_SEED));
		crops.add(Crop.unprotectable("Mushrooms and belladonna", ItemID.MUSHROOM_SEED, ItemID.BELLADONNA_SEED));
		crops.add(Crop.immune("Hespori", ItemID.HESPORI_SEED));
		crops.add(Crop.immune("Anima plants", ItemID.ATTAS_SEED, ItemID.IASOR_SEED, ItemID.KRONOS_SEED));

		// Coral fragments
		crops.add(Crop.paid("Elkhorn coral", pay(5, GIANT_SEAWEED), ItemID.CORAL_ELKHORN_FRAG));
		crops.add(Crop.paid("Pillar coral", pay(5, ELKHORN_CORAL), ItemID.CORAL_PILLAR_FRAG));
		crops.add(Crop.paid("Umbral coral", pay(5, PILLAR_CORAL), ItemID.CORAL_UMBRAL_FRAG));

		return crops;
	}

	private static Payment pay(int quantity, PaymentItem item)
	{
		return Payment.of(quantity, item);
	}

	private static Crop tree(String name, Payment payment, int seed, int seedling, int wateredSeedling, int sapling)
	{
		return Crop.paid(name, payment, seed, seedling, wateredSeedling, sapling);
	}
}
