package com.patchprotectiontooltip;

import java.util.Collections;
import java.util.List;

/**
 * What hovering a payment item should tell: which crops it helps to protect.
 */
final class PaymentInfo
{
	enum Stage
	{
		/** The item is accepted as it is: an ordinary item, or a full sack or basket. */
		ACCEPTED,
		/** A sack or basket that is not full yet, so a farmer will not take it. */
		PARTIAL,
		/** Produce that has to be put in a sack or basket first. */
		LOOSE
	}

	static final class ProtectedCrop
	{
		private final String cropName;
		private final int quantity;
		private final List<Payment.Requirement> alsoNeeded;

		ProtectedCrop(String cropName, int quantity, List<Payment.Requirement> alsoNeeded)
		{
			this.cropName = cropName;
			this.quantity = quantity;
			this.alsoNeeded = Collections.unmodifiableList(alsoNeeded);
		}

		String getCropName()
		{
			return cropName;
		}

		/**
		 * @return how many of the item (or of its sacks or baskets) the farmer wants
		 */
		int getQuantity()
		{
			return quantity;
		}

		/**
		 * @return the other items the farmer wants for the same crop, which is only the case for spirit trees
		 */
		List<Payment.Requirement> getAlsoNeeded()
		{
			return alsoNeeded;
		}
	}

	private final PaymentItem item;
	private final Stage stage;
	private final List<ProtectedCrop> crops;

	PaymentInfo(PaymentItem item, Stage stage, List<ProtectedCrop> crops)
	{
		this.item = item;
		this.stage = stage;
		this.crops = Collections.unmodifiableList(crops);
	}

	PaymentItem getItem()
	{
		return item;
	}

	Stage getStage()
	{
		return stage;
	}

	/**
	 * @return the crops this item protects, the cheapest first
	 */
	List<ProtectedCrop> getCrops()
	{
		return crops;
	}
}
