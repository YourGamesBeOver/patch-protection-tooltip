package com.patchprotectiontooltip;

import static org.junit.Assert.assertEquals;
import java.util.HashMap;
import java.util.Map;
import net.runelite.api.Item;
import net.runelite.api.gameval.ItemID;
import org.junit.Test;

public class InventoryCountsTest
{
	// Stands in for the noted coconut, which maps back to the normal coconut like ItemManager.canonicalize does
	private static final int NOTED_COCONUT = 1_000_000;

	@Test
	public void notedAndNormalItemsAreSummed()
	{
		InventoryCounts counts = InventoryCounts.of(
			new Item[]{new Item(NOTED_COCONUT, 24), new Item(ItemID.COCONUT, 1)}, InventoryCountsTest::canonicalize);

		assertEquals(25, counts.count(ItemID.COCONUT));
		assertEquals(0, counts.count(NOTED_COCONUT));
	}

	@Test
	public void everyStackIsSummed()
	{
		InventoryCounts counts = InventoryCounts.of(
			new Item[]{new Item(ItemID.SACK_CABBAGE_10, 1), new Item(ItemID.COINS, 5), new Item(ItemID.SACK_CABBAGE_10, 1)},
			InventoryCountsTest::canonicalize);

		assertEquals(2, counts.count(ItemID.SACK_CABBAGE_10));
		assertEquals(5, counts.count(ItemID.COINS));
	}

	@Test
	public void emptySlotsAndMissingItemsCountAsNothing()
	{
		InventoryCounts counts = InventoryCounts.of(
			new Item[]{new Item(-1, 0), new Item(-1, -1), new Item(ItemID.COCONUT, 0), null}, InventoryCountsTest::canonicalize);

		assertEquals(0, counts.count(ItemID.COCONUT));
		assertEquals(0, counts.count(-1));
		assertEquals(0, InventoryCounts.of(null, InventoryCountsTest::canonicalize).count(ItemID.COCONUT));
	}

	@Test
	public void hugeStacksDoNotOverflow()
	{
		InventoryCounts counts = InventoryCounts.of(
			new Item[]{new Item(ItemID.COCONUT, Integer.MAX_VALUE), new Item(NOTED_COCONUT, Integer.MAX_VALUE)},
			InventoryCountsTest::canonicalize);

		assertEquals(Integer.MAX_VALUE, counts.count(ItemID.COCONUT));
	}

	@Test
	public void paymentItemsCountOnlyFullContainers()
	{
		Map<Integer, Integer> carried = new HashMap<>();
		carried.put(ItemID.SACK_CABBAGE_10, 1);
		carried.put(ItemID.SACK_CABBAGE_9, 1);
		carried.put(ItemID.CABBAGE, 10);
		InventoryCounts counts = itemId -> carried.getOrDefault(itemId, 0);

		assertEquals(1, PaymentItems.CABBAGE_SACK.countIn(counts));
		assertEquals(0, PaymentItems.ONION_SACK.countIn(counts));
		assertEquals(0, PaymentItems.COCONUT.countIn(counts));
	}

	private static int canonicalize(int itemId)
	{
		return itemId == NOTED_COCONUT ? ItemID.COCONUT : itemId;
	}
}
