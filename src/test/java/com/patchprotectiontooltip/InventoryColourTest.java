package com.patchprotectiontooltip;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import java.util.HashMap;
import java.util.Map;
import net.runelite.api.gameval.ItemID;
import net.runelite.client.util.Text;
import org.junit.Test;

/**
 * Tooltips that are coloured by what the player carries: green is enough, yellow is some, red is none.
 * The wording is the same as without colours.
 */
public class InventoryColourTest
{
	@Test
	public void saplingIsRedYellowOrGreenAroundTheRequiredAmount()
	{
		int sapling = ItemID.PLANTPOT_MAGIC_TREE_SAPLING;

		assertEquals(protection(red("25 coconuts")), tooltip(sapling, carrying()));
		assertEquals(protection(yellow("25 coconuts")), tooltip(sapling, carrying(ItemID.COCONUT, 1)));
		assertEquals(protection(yellow("25 coconuts")), tooltip(sapling, carrying(ItemID.COCONUT, 24)));
		assertEquals(protection(green("25 coconuts")), tooltip(sapling, carrying(ItemID.COCONUT, 25)));
		assertEquals(protection(green("25 coconuts")), tooltip(sapling, carrying(ItemID.COCONUT, 30)));
	}

	@Test
	public void everyStageOfASeedIsColoured()
	{
		String yellowText = protection(yellow("25 coconuts"));
		InventoryCounts counts = carrying(ItemID.COCONUT, 24);

		assertEquals(yellowText, tooltip(ItemID.MAGIC_TREE_SEED, counts));
		assertEquals(yellowText, tooltip(ItemID.PLANTPOT_MAGIC_TREE_SEED, counts));
		assertEquals(yellowText, tooltip(ItemID.PLANTPOT_MAGIC_TREE_SEED_WATERED, counts));
		assertEquals(yellowText, tooltip(ItemID.PLANTPOT_MAGIC_TREE_SAPLING, counts));
	}

	@Test
	public void coconutsColourEachCropOnItsOwn()
	{
		assertEquals(protects(red("Dragonfruit tree (15)"), red("Magic tree (25)")),
			tooltip(ItemID.COCONUT, carrying()));
		assertEquals(protects(yellow("Dragonfruit tree (15)"), yellow("Magic tree (25)")),
			tooltip(ItemID.COCONUT, carrying(ItemID.COCONUT, 14)));
		assertEquals(protects(green("Dragonfruit tree (15)"), yellow("Magic tree (25)")),
			tooltip(ItemID.COCONUT, carrying(ItemID.COCONUT, 24)));
		assertEquals(protects(green("Dragonfruit tree (15)"), green("Magic tree (25)")),
			tooltip(ItemID.COCONUT, carrying(ItemID.COCONUT, 25)));
	}

	@Test
	public void spiritTreeSeedColoursEachRequirementSeparately()
	{
		InventoryCounts counts = carrying(ItemID.MM_MONKEY_NUTS, 3, ItemID.LUNAR_GROUNDTOOTH, 1);

		assertEquals(orange("Protection:") + " "
				+ yellow("5 monkey nuts") + grey(", ")
				+ red("1 monkey bar") + grey(" and ")
				+ green("1 ground tooth"),
			tooltip(ItemID.SPIRIT_TREE_SEED, counts));
	}

	@Test
	public void spiritTreeItemsColourEachRequirementAndTheCropName()
	{
		assertEquals(protects(yellow("Spirit tree") + grey(" (") + green("5")
				+ grey(", plus ") + red("1 monkey bar") + grey(" and ") + red("1 ground tooth")
				+ grey(")")),
			tooltip(ItemID.MM_MONKEY_NUTS, carrying(ItemID.MM_MONKEY_NUTS, 5)));

		assertEquals(protects(green("Spirit tree") + grey(" (") + green("1")
				+ grey(", plus ") + green("5 monkey nuts") + grey(" and ") + green("1 ground tooth")
				+ grey(")")),
			tooltip(ItemID.MM_MONKEY_BAR,
				carrying(ItemID.MM_MONKEY_NUTS, 5, ItemID.MM_MONKEY_BAR, 1, ItemID.LUNAR_GROUNDTOOTH, 1)));

		assertEquals(protects(red("Spirit tree") + grey(" (") + red("1")
				+ grey(", plus ") + red("5 monkey nuts") + grey(" and ") + red("1 monkey bar")
				+ grey(")")),
			tooltip(ItemID.LUNAR_GROUNDTOOTH, carrying()));
	}

	@Test
	public void onlyFullSacksAndBasketsCount()
	{
		assertEquals(protection(green("1 full sack of potatoes")),
			tooltip(ItemID.ONION_SEED, carrying(ItemID.SACK_POTATO_10, 1)));
		assertEquals(protection(red("1 full sack of potatoes")),
			tooltip(ItemID.ONION_SEED, carrying(ItemID.SACK_POTATO_9, 1, ItemID.POTATO, 10)));
		assertEquals(protection(yellow("3 full baskets of strawberries")),
			tooltip(ItemID.DWELLBERRY_BUSH_SEED, carrying(ItemID.BASKET_STRAWBERRY_5, 2, ItemID.BASKET_STRAWBERRY_4, 1)));
	}

	@Test
	public void sacksColourEachCropOnItsOwn()
	{
		assertEquals(protects(green("Tomato (2 sacks)"), yellow("Krandorian hops (3 sacks)"),
				yellow("Redberry bush (4 sacks)")),
			tooltip(ItemID.SACK_CABBAGE_10, carrying(ItemID.SACK_CABBAGE_10, 2)));
	}

	@Test
	public void partlyFilledAndLooseItemsAreColouredByTheFullOnesCarriedAndKeepTheirNote()
	{
		InventoryCounts counts = carrying(ItemID.SACK_CABBAGE_10, 3, ItemID.SACK_CABBAGE_4, 1, ItemID.CABBAGE, 9);
		String crops = protects(green("Tomato (2 sacks)"), green("Krandorian hops (3 sacks)"),
			yellow("Redberry bush (4 sacks)"));

		assertEquals(crops + "</br>" + orange("Not full:") + " " + grey("farmers need a full sack (10)"),
			tooltip(ItemID.SACK_CABBAGE_4, counts));
		assertEquals(crops + "</br>" + orange("Loose:") + " " + grey("farmers need a full sack (10)"),
			tooltip(ItemID.CABBAGE, counts));
	}

	@Test
	public void seedsThatCannotBePaidForAreNotColoured()
	{
		InventoryCounts counts = carrying(ItemID.COCONUT, 100);

		for (int seed : new int[]{ItemID.GUAM_SEED, ItemID.KRONOS_SEED, ItemID.GRAPE_SEED, ItemID.MARIGOLD_SEED})
		{
			assertEquals(ProtectionTooltipText.forItem(seed, true, true, null), tooltip(seed, counts));
		}
	}

	@Test
	public void textOnlyPaymentsAreNotColoured()
	{
		Protection textOnly = Protection.payment("2 buckets of compost");

		assertEquals(ProtectionTooltipText.format(textOnly, null), ProtectionTooltipText.format(textOnly, carrying()));
	}

	@Test
	public void anItemThatIsBothASeedAndAPaymentShowsBothColouredTexts()
	{
		InventoryCounts counts = carrying(ItemID.BUCKET_COMPOST, 2);
		Protection seed = ProtectionData.forItem(ItemID.POTATO_SEED);
		PaymentInfo payment = ProtectionData.paymentInfo(ItemID.BUCKET_COMPOST);

		assertEquals(protection(green("2 buckets of compost")) + "</br>"
				+ protects(green("Potato (2)"), yellow("Barley (3)")),
			ProtectionTooltipText.forItem(seed, payment, true, true, counts));
	}

	@Test
	public void everyPaidCropIsGreenWithEnoughAndRedWithNothing()
	{
		int checked = 0;
		for (Crop crop : Crops.ALL)
		{
			Payment payment = crop.getPayment();
			if (payment == null)
			{
				continue;
			}

			Map<Integer, Integer> enough = new HashMap<>();
			for (Payment.Requirement requirement : payment.getRequirements())
			{
				enough.put(requirement.getItem().getAcceptedIds().get(0), requirement.getQuantity());
			}

			for (int itemId : crop.getItemIds())
			{
				String full = tooltip(itemId, carrying(enough));
				assertNotNull(crop.getName(), full);
				assertTrue(crop.getName(), full.contains("<col=00ff00>"));
				assertFalse(crop.getName(), full.contains("<col=ffff00>") || full.contains("<col=ff4040>"));

				String none = tooltip(itemId, carrying());
				assertTrue(crop.getName(), none.contains("<col=ff4040>"));
				assertFalse(crop.getName(), none.contains("<col=00ff00>") || none.contains("<col=ffff00>"));

				// Colours only: the wording is the same as without an inventory
				String plain = "Protection: " + payment.describe();
				assertEquals(crop.getName(), plain, Text.removeTags(full));
				assertEquals(crop.getName(), plain, Text.removeTags(none));
			}
			checked++;
		}
		assertTrue(checked > 50);
	}

	private static String tooltip(int itemId, InventoryCounts counts)
	{
		return ProtectionTooltipText.forItem(itemId, true, true, counts);
	}

	private static String protection(String payment)
	{
		return orange("Protection:") + " " + payment;
	}

	private static String protects(String... crops)
	{
		StringBuilder text = new StringBuilder(orange("Protects:")).append(' ');
		for (int i = 0; i < crops.length; i++)
		{
			text.append(i > 0 ? grey(", ") : "").append(crops[i]);
		}
		return text.toString();
	}

	private static InventoryCounts carrying(int... itemIdAndQuantityPairs)
	{
		Map<Integer, Integer> counts = new HashMap<>();
		for (int i = 0; i < itemIdAndQuantityPairs.length; i += 2)
		{
			counts.put(itemIdAndQuantityPairs[i], itemIdAndQuantityPairs[i + 1]);
		}
		return carrying(counts);
	}

	private static InventoryCounts carrying(Map<Integer, Integer> counts)
	{
		return itemId -> counts.getOrDefault(itemId, 0);
	}

	private static String orange(String text)
	{
		return colour("ffc800", text);
	}

	private static String grey(String text)
	{
		return colour("c0c0c0", text);
	}

	private static String green(String text)
	{
		return colour("00ff00", text);
	}

	private static String yellow(String text)
	{
		return colour("ffff00", text);
	}

	private static String red(String text)
	{
		return colour("ff4040", text);
	}

	private static String colour(String hex, String text)
	{
		return "<col=" + hex + ">" + text + "</col>";
	}
}
