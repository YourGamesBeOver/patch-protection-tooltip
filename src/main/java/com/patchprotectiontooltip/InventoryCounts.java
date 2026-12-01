package com.patchprotectiontooltip;

import java.util.HashMap;
import java.util.Map;
import java.util.function.IntUnaryOperator;
import javax.annotation.Nullable;
import net.runelite.api.Item;

/**
 * How many of each item the player is carrying.
 */
interface InventoryCounts
{
	/**
	 * @param itemId a canonical item id, i.e. not noted and not a placeholder
	 * @return the total quantity of the item over all stacks, noted or not
	 */
	int count(int itemId);

	/**
	 * @param items        the contents of the inventory, empty slots included
	 * @param canonicalize maps an item id to its canonical id, so that noted items count as the normal item
	 */
	static InventoryCounts of(@Nullable Item[] items, IntUnaryOperator canonicalize)
	{
		final Map<Integer, Integer> totals = new HashMap<>();
		if (items != null)
		{
			for (Item item : items)
			{
				if (item == null || item.getId() <= 0 || item.getQuantity() <= 0)
				{
					continue;
				}

				// Saturate instead of overflowing; stacks of farming items never get near this
				totals.merge(canonicalize.applyAsInt(item.getId()), item.getQuantity(),
					(a, b) -> (int) Math.min((long) a + b, Integer.MAX_VALUE));
			}
		}
		return itemId -> totals.getOrDefault(itemId, 0);
	}
}
