package com.patchprotectiontooltip;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import net.runelite.api.gameval.ItemID;
import net.runelite.client.util.Text;
import org.junit.Test;

/**
 * Tooltip text without any inventory information, which is what the plugin shows when colouring is off.
 */
public class ProtectionTooltipTextTest
{
	@Test
	public void paymentShowsProtectionLabelAndPayment()
	{
		Protection protection = Protection.payment("2 buckets of compost");

		assertEquals("<col=ffc800>Protection:</col> <col=c0c0c0>2 buckets of compost</col>",
			ProtectionTooltipText.format(protection, null));
		assertEquals("Protection: 2 buckets of compost",
			Text.removeTags(ProtectionTooltipText.format(protection, null)));
	}

	@Test
	public void freeProtection()
	{
		assertEquals("Protection: free", Text.removeTags(ProtectionTooltipText.format(Protection.FREE, null)));
	}

	@Test
	public void immuneCrop()
	{
		assertEquals("Immune to disease", Text.removeTags(ProtectionTooltipText.format(Protection.IMMUNE, null)));
	}

	@Test
	public void unprotectableCrop()
	{
		assertEquals("Can't be protected", Text.removeTags(ProtectionTooltipText.format(Protection.NONE, null)));
	}

	@Test
	public void fullSackListsTheCropsItProtects()
	{
		String text = ProtectionTooltipText.forItem(ItemID.SACK_CABBAGE_10, true, true, null);

		assertEquals("<col=ffc800>Protects:</col> "
			+ "<col=c0c0c0>Tomato (2 sacks), Krandorian hops (3 sacks), Redberry bush (4 sacks)</col>", text);
	}

	@Test
	public void ordinaryPaymentItemsShowPlainQuantities()
	{
		assertEquals("Protects: Dragonfruit tree (15), Magic tree (25)", plain(ItemID.COCONUT));
		assertEquals("Protects: Teak tree (15)", plain(ItemID.LIMPWURT_ROOT));
	}

	@Test
	public void partlyFilledContainersSayThatFarmersNeedAFullOne()
	{
		assertEquals("Protects: Tomato (2 sacks), Krandorian hops (3 sacks), Redberry bush (4 sacks)"
				+ "\nNot full: farmers need a full sack (10)",
			plain(ItemID.SACK_CABBAGE_4));
		assertEquals("Protects: Yanillian hops (1 basket), Oak tree (1 basket), Cadavaberry bush (3 baskets)"
				+ "\nNot full: farmers need a full basket (5)",
			plain(ItemID.BASKET_TOMATO_2));
	}

	@Test
	public void fullContainersHaveNoNote()
	{
		assertFalse(ProtectionTooltipText.forItem(ItemID.SACK_CABBAGE_10, true, true, null).contains("</br>"));
		assertFalse(ProtectionTooltipText.forItem(ItemID.BASKET_TOMATO_5, true, true, null).contains("</br>"));
	}

	@Test
	public void looseProduceSaysThatFarmersNeedAFullContainer()
	{
		assertEquals("Protects: Onion (1 sack)\nLoose: farmers need a full sack (10)", plain(ItemID.POTATO));
		assertEquals("Protects: Strawberry (1 basket), Willow tree (1 basket), Banana tree (4 baskets)"
				+ "\nLoose: farmers need a full basket (5)",
			plain(ItemID.COOKING_APPLE));
	}

	@Test
	public void spiritTreeItemsMentionTheOtherTwo()
	{
		assertEquals("Protects: Spirit tree (5, plus 1 monkey bar and 1 ground tooth)", plain(ItemID.MM_MONKEY_NUTS));
		assertEquals("Protects: Spirit tree (1, plus 5 monkey nuts and 1 ground tooth)", plain(ItemID.MM_MONKEY_BAR));
		assertEquals("Protects: Spirit tree (1, plus 5 monkey nuts and 1 monkey bar)", plain(ItemID.LUNAR_GROUNDTOOTH));
	}

	@Test
	public void protectedCropsToggleOnlyAffectsPaymentItems()
	{
		assertNull(ProtectionTooltipText.forItem(ItemID.SACK_CABBAGE_10, true, false, null));
		assertNull(ProtectionTooltipText.forItem(ItemID.POTATO, true, false, null));
		assertEquals(ProtectionTooltipText.format(ProtectionData.forItem(ItemID.POTATO_SEED), null),
			ProtectionTooltipText.forItem(ItemID.POTATO_SEED, true, false, null));
	}

	@Test
	public void withoutPaymentToggleOnlyAffectsSeedsThatCannotBePaidFor()
	{
		assertNull(ProtectionTooltipText.forItem(ItemID.GUAM_SEED, false, true, null));
		assertNull(ProtectionTooltipText.forItem(ItemID.KRONOS_SEED, false, true, null));
		assertNull(ProtectionTooltipText.forItem(ItemID.GRAPE_SEED, false, true, null));
		assertEquals("Protection: 2 buckets of compost", plain(ItemID.POTATO_SEED, false, true));
		assertEquals("Protects: Onion (1 sack)", plain(ItemID.SACK_POTATO_10, false, true));
	}

	@Test
	public void nothingIsShownForOtherItems()
	{
		assertNull(ProtectionTooltipText.forItem(ItemID.COINS, true, true, null));
		assertNull(ProtectionTooltipText.forItem(-1, true, true, null));
	}

	@Test
	public void anItemThatIsBothASeedAndAPaymentShowsBothTexts()
	{
		Protection seed = Protection.payment("2 buckets of compost");
		PaymentInfo payment = ProtectionData.paymentInfo(ItemID.SACK_CABBAGE_10);

		assertEquals(ProtectionTooltipText.format(seed, null) + "</br>" + ProtectionTooltipText.format(payment, null),
			ProtectionTooltipText.forItem(seed, payment, true, true, null));
		assertEquals(ProtectionTooltipText.format(seed, null),
			ProtectionTooltipText.forItem(seed, payment, true, false, null));
		assertEquals(ProtectionTooltipText.format(payment, null),
			ProtectionTooltipText.forItem(Protection.NONE, payment, false, true, null));
	}

	private static String plain(int itemId)
	{
		return plain(itemId, true, true);
	}

	private static String plain(int itemId, boolean showWithoutPayment, boolean showProtectedCrops)
	{
		return Text.removeTags(ProtectionTooltipText.forItem(itemId, showWithoutPayment, showProtectedCrops, null)
			.replace("</br>", "\n"));
	}
}
