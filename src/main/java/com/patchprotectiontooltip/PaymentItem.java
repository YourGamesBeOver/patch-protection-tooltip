package com.patchprotectiontooltip;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Something a farmer accepts as (part of) a payment, together with every item id that counts as it.
 *
 * Sacks and baskets are special: a farmer only accepts them when full, so besides the full
 * container there are partly filled containers and the loose produce used to fill them.
 */
final class PaymentItem
{
	enum Container
	{
		SACK("sack", 10),
		BASKET("basket", 5);

		private final String noun;
		private final int capacity;

		Container(String noun, int capacity)
		{
			this.noun = noun;
			this.capacity = capacity;
		}

		String getNoun()
		{
			return noun;
		}

		int getCapacity()
		{
			return capacity;
		}
	}

	private final String singular;
	private final String plural;
	private final Container container;
	private final List<Integer> acceptedIds;
	private final List<Integer> partialIds;
	private final List<Integer> looseIds;

	private PaymentItem(
		String singular,
		String plural,
		Container container,
		List<Integer> acceptedIds,
		List<Integer> partialIds,
		List<Integer> looseIds)
	{
		this.singular = Objects.requireNonNull(singular, "singular");
		this.plural = Objects.requireNonNull(plural, "plural");
		this.container = container;
		this.acceptedIds = Collections.unmodifiableList(acceptedIds);
		this.partialIds = Collections.unmodifiableList(partialIds);
		this.looseIds = Collections.unmodifiableList(looseIds);
	}

	/**
	 * An ordinary item, e.g. {@code of("curry leaf", "curry leaves", ItemID.CURRY_LEAF)}.
	 *
	 * @param itemIds every item id a farmer accepts for this item
	 */
	static PaymentItem of(String singular, String plural, int... itemIds)
	{
		return new PaymentItem(singular, plural, null, toList(itemIds), new ArrayList<Integer>(), new ArrayList<Integer>());
	}

	/**
	 * An item without a distinct plural, e.g. {@code uncountable("grain", ItemID.GRAIN)}.
	 */
	static PaymentItem uncountable(String name, int... itemIds)
	{
		return of(name, name, itemIds);
	}

	/**
	 * A sack or basket that has to be full.
	 *
	 * @param produce      what it holds, in plural, e.g. "cabbages"
	 * @param fillLevelIds the container's item ids ordered by how much is in it, so the first has one
	 *                     piece of produce and the last is full
	 * @param looseIds     the loose produce that is put into the container
	 */
	static PaymentItem container(Container container, String produce, int[] fillLevelIds, int... looseIds)
	{
		if (fillLevelIds.length != container.getCapacity())
		{
			throw new IllegalArgumentException("A " + container.getNoun() + " of " + produce
				+ " needs " + container.getCapacity() + " fill levels, got " + fillLevelIds.length);
		}

		List<Integer> levels = toList(fillLevelIds);
		int full = levels.size() - 1;
		return new PaymentItem(
			"full " + container.getNoun() + " of " + produce,
			"full " + container.getNoun() + "s of " + produce,
			container,
			new ArrayList<>(levels.subList(full, levels.size())),
			new ArrayList<>(levels.subList(0, full)),
			toList(looseIds));
	}

	/**
	 * @return the item with a quantity, e.g. "2 full sacks of cabbages"
	 */
	String describe(int quantity)
	{
		return quantity + " " + (quantity == 1 ? singular : plural);
	}

	/**
	 * @return the quantity as shown next to a crop in the tooltip: "3" or, for containers, "3 sacks"
	 */
	String quantityLabel(int quantity)
	{
		if (container == null)
		{
			return String.valueOf(quantity);
		}
		return quantity + " " + container.getNoun() + (quantity == 1 ? "" : "s");
	}

	/**
	 * @return the quantity the player has of this item, which is the number of full sacks or baskets for
	 * containers: partly filled ones and loose produce do not count towards a payment
	 */
	int countIn(InventoryCounts counts)
	{
		int total = 0;
		for (int itemId : acceptedIds)
		{
			total += counts.count(itemId);
		}
		return total;
	}

	/**
	 * @return the sack or basket kind, or null for ordinary items
	 */
	Container getContainer()
	{
		return container;
	}

	/**
	 * @return ids a farmer accepts: the item itself, or the full sack or basket
	 */
	List<Integer> getAcceptedIds()
	{
		return acceptedIds;
	}

	/**
	 * @return ids of sacks or baskets that are not full yet
	 */
	List<Integer> getPartialIds()
	{
		return partialIds;
	}

	/**
	 * @return ids of the loose produce that goes into the sack or basket
	 */
	List<Integer> getLooseIds()
	{
		return looseIds;
	}

	private static List<Integer> toList(int[] ids)
	{
		List<Integer> list = new ArrayList<>(ids.length);
		for (int id : ids)
		{
			list.add(id);
		}
		return list;
	}
}
