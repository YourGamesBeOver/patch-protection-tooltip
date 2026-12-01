package com.patchprotectiontooltip;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

/**
 * Lookups derived from {@link Crops}: how a farmer treats the crop an item grows, and which crops an item
 * helps to protect when it is handed over as payment.
 */
final class ProtectionData
{
	private static final Map<Integer, Protection> BY_ITEM_ID = buildProtections();
	private static final Map<Integer, PaymentInfo> BY_PAYMENT_ID = buildPaymentIndex();

	private ProtectionData()
	{
	}

	/**
	 * @return the protection for the given (canonical) item id, or null if it does not grow a crop
	 */
	@Nullable
	static Protection forItem(int itemId)
	{
		return BY_ITEM_ID.get(itemId);
	}

	/**
	 * @return the ids of every seed, seedling, sapling and fragment that grows a crop
	 */
	static Set<Integer> itemIds()
	{
		return BY_ITEM_ID.keySet();
	}

	/**
	 * @return which crops the given (canonical) item id helps to protect, or null if it is not a payment item
	 */
	@Nullable
	static PaymentInfo paymentInfo(int itemId)
	{
		return BY_PAYMENT_ID.get(itemId);
	}

	/**
	 * @return the ids of every item that has a {@link #paymentInfo(int)}
	 */
	static Set<Integer> paymentItemIds()
	{
		return BY_PAYMENT_ID.keySet();
	}

	private static Map<Integer, Protection> buildProtections()
	{
		Map<Integer, Protection> protections = new HashMap<>();
		for (Crop crop : Crops.ALL)
		{
			for (int itemId : crop.getItemIds())
			{
				if (protections.put(itemId, crop.getProtection()) != null)
				{
					throw new IllegalStateException("Duplicate farming item id " + itemId);
				}
			}
		}
		return Collections.unmodifiableMap(protections);
	}

	private static Map<Integer, PaymentInfo> buildPaymentIndex()
	{
		// PaymentItem has no equals(), so every payment item is one entry
		Map<PaymentItem, List<PaymentInfo.ProtectedCrop>> cropsByItem = new LinkedHashMap<>();
		for (Crop crop : Crops.ALL)
		{
			Payment payment = crop.getPayment();
			if (payment == null)
			{
				continue;
			}

			for (Payment.Requirement requirement : payment.getRequirements())
			{
				List<Payment.Requirement> others = new ArrayList<>(payment.getRequirements());
				others.remove(requirement);

				List<PaymentInfo.ProtectedCrop> crops = cropsByItem.get(requirement.getItem());
				if (crops == null)
				{
					crops = new ArrayList<>();
					cropsByItem.put(requirement.getItem(), crops);
				}
				crops.add(new PaymentInfo.ProtectedCrop(crop.getName(), requirement.getQuantity(), others));
			}
		}

		Map<Integer, PaymentInfo> index = new HashMap<>();
		for (Map.Entry<PaymentItem, List<PaymentInfo.ProtectedCrop>> entry : cropsByItem.entrySet())
		{
			PaymentItem item = entry.getKey();
			List<PaymentInfo.ProtectedCrop> crops = new ArrayList<>(entry.getValue());
			// Stable, so crops that need the same amount stay in the order of the crop table
			Collections.sort(crops, (a, b) -> Integer.compare(a.getQuantity(), b.getQuantity()));

			register(index, item.getAcceptedIds(), new PaymentInfo(item, PaymentInfo.Stage.ACCEPTED, crops));
			register(index, item.getPartialIds(), new PaymentInfo(item, PaymentInfo.Stage.PARTIAL, crops));
			register(index, item.getLooseIds(), new PaymentInfo(item, PaymentInfo.Stage.LOOSE, crops));
		}
		return Collections.unmodifiableMap(index);
	}

	private static void register(Map<Integer, PaymentInfo> index, List<Integer> itemIds, PaymentInfo info)
	{
		for (int itemId : itemIds)
		{
			if (index.put(itemId, info) != null)
			{
				throw new IllegalStateException("Duplicate payment item id " + itemId);
			}
		}
	}
}
