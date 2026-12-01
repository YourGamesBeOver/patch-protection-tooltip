package com.patchprotectiontooltip;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;

/**
 * A crop (or group of crops that are treated the same way), the items that grow it and how a farmer
 * protects it. Defined once here; the seed tooltips and the payment item tooltips are both derived from it.
 */
final class Crop
{
	private final String name;
	private final List<Integer> itemIds;
	private final Protection protection;
	private final Payment payment;

	private Crop(String name, int[] itemIds, Protection protection, @Nullable Payment payment)
	{
		this.name = Objects.requireNonNull(name, "name");
		this.protection = protection;
		this.payment = payment;

		List<Integer> ids = new ArrayList<>(itemIds.length);
		for (int id : itemIds)
		{
			ids.add(id);
		}
		this.itemIds = Collections.unmodifiableList(ids);
	}

	/**
	 * @param itemIds the seed, and for most crops the planted and watered seedling and the sapling
	 */
	static Crop paid(String name, Payment payment, int... itemIds)
	{
		Objects.requireNonNull(payment, "payment");
		return new Crop(name, itemIds, Protection.payment(payment), payment);
	}

	static Crop free(String name, int... itemIds)
	{
		return new Crop(name, itemIds, Protection.FREE, null);
	}

	static Crop immune(String name, int... itemIds)
	{
		return new Crop(name, itemIds, Protection.IMMUNE, null);
	}

	static Crop unprotectable(String name, int... itemIds)
	{
		return new Crop(name, itemIds, Protection.NONE, null);
	}

	String getName()
	{
		return name;
	}

	List<Integer> getItemIds()
	{
		return itemIds;
	}

	Protection getProtection()
	{
		return protection;
	}

	/**
	 * @return what a farmer asks for, or null if the crop is not protected by payment
	 */
	@Nullable
	Payment getPayment()
	{
		return payment;
	}
}
