package com.patchprotectiontooltip;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.runelite.api.gameval.ItemID;
import org.junit.Test;

public class PaymentIndexTest
{
	@Test
	public void cabbageSackProtectsExactlyThreeCrops()
	{
		PaymentInfo info = ProtectionData.paymentInfo(ItemID.SACK_CABBAGE_10);

		assertNotNull(info);
		assertEquals(PaymentInfo.Stage.ACCEPTED, info.getStage());
		assertEquals(Arrays.asList("Tomato=2", "Krandorian hops=3", "Redberry bush=4"), summary(info));
	}

	@Test
	public void compostIsOnlyTheRegularBucket()
	{
		PaymentInfo info = ProtectionData.paymentInfo(ItemID.BUCKET_COMPOST);

		assertNotNull(info);
		assertEquals(Arrays.asList("Potato=2", "Barley=3"), summary(info));
		assertNull(ProtectionData.paymentInfo(ItemID.BUCKET_SUPERCOMPOST));
		assertNull(ProtectionData.paymentInfo(ItemID.BUCKET_ULTRACOMPOST));
	}

	@Test
	public void cropsAreListedCheapestFirst()
	{
		assertEquals(Arrays.asList("Yanillian hops=1", "Oak tree=1", "Cadavaberry bush=3"),
			summary(ProtectionData.paymentInfo(ItemID.BASKET_TOMATO_5)));
		assertEquals(Arrays.asList("Strawberry=1", "Willow tree=1", "Banana tree=4"),
			summary(ProtectionData.paymentInfo(ItemID.BASKET_APPLE_5)));
	}

	@Test
	public void partlyFilledSacksAndBasketsAreMarkedPartial()
	{
		PaymentInfo partialSack = ProtectionData.paymentInfo(ItemID.SACK_CABBAGE_4);
		assertNotNull(partialSack);
		assertEquals(PaymentInfo.Stage.PARTIAL, partialSack.getStage());
		assertEquals(summary(ProtectionData.paymentInfo(ItemID.SACK_CABBAGE_10)), summary(partialSack));

		PaymentInfo partialBasket = ProtectionData.paymentInfo(ItemID.BASKET_TOMATO_4);
		assertNotNull(partialBasket);
		assertEquals(PaymentInfo.Stage.PARTIAL, partialBasket.getStage());

		assertEquals(PaymentInfo.Stage.ACCEPTED, ProtectionData.paymentInfo(ItemID.BASKET_TOMATO_5).getStage());
		assertEquals(PaymentInfo.Stage.ACCEPTED, ProtectionData.paymentInfo(ItemID.SACK_POTATO_10).getStage());
	}

	@Test
	public void everyContainerHasExactlyOneFullIdAndTheRestPartial()
	{
		for (PaymentItem item : paymentItems())
		{
			PaymentItem.Container container = item.getContainer();
			if (container == null)
			{
				assertTrue(item.getPartialIds().isEmpty());
				assertTrue(item.getLooseIds().isEmpty());
				continue;
			}

			assertEquals(1, item.getAcceptedIds().size());
			assertEquals(container.getCapacity() - 1, item.getPartialIds().size());
			assertFalse(item.getLooseIds().isEmpty());
		}
	}

	@Test
	public void looseProduceIsMarkedLooseAndPointsAtTheFullContainer()
	{
		int[][] looseAndFull = {
			{ItemID.POTATO, ItemID.SACK_POTATO_10},
			{ItemID.ONION, ItemID.SACK_ONION_10},
			{ItemID.CABBAGE, ItemID.SACK_CABBAGE_10},
			{ItemID.COOKING_APPLE, ItemID.BASKET_APPLE_5},
			{ItemID.ORANGE, ItemID.BASKET_ORANGE_5},
			{ItemID.STRAWBERRY, ItemID.BASKET_STRAWBERRY_5},
			{ItemID.BANANA, ItemID.BASKET_BANANA_5},
			{ItemID.TOMATO, ItemID.BASKET_TOMATO_5},
		};
		for (int[] pair : looseAndFull)
		{
			PaymentInfo loose = ProtectionData.paymentInfo(pair[0]);
			assertNotNull("Loose item " + pair[0], loose);
			assertEquals(PaymentInfo.Stage.LOOSE, loose.getStage());
			assertEquals(summary(ProtectionData.paymentInfo(pair[1])), summary(loose));
		}
	}

	@Test
	public void spiritTreeNeedsThreeItemsAndEachMentionsTheOtherTwo()
	{
		PaymentInfo nuts = ProtectionData.paymentInfo(ItemID.MM_MONKEY_NUTS);
		PaymentInfo bar = ProtectionData.paymentInfo(ItemID.MM_MONKEY_BAR);
		PaymentInfo tooth = ProtectionData.paymentInfo(ItemID.LUNAR_GROUNDTOOTH);

		assertEquals(Arrays.asList("Spirit tree=5"), summary(nuts));
		assertEquals(Arrays.asList("Spirit tree=1"), summary(bar));
		assertEquals(Arrays.asList("Spirit tree=1"), summary(tooth));
		assertEquals("1 monkey bar and 1 ground tooth", also(nuts));
		assertEquals("5 monkey nuts and 1 ground tooth", also(bar));
		assertEquals("5 monkey nuts and 1 monkey bar", also(tooth));
	}

	@Test
	public void everyPaidCropsPaymentItemsResolveToIds()
	{
		int paidCrops = 0;
		for (Crop crop : Crops.ALL)
		{
			Payment payment = crop.getPayment();
			if (payment == null)
			{
				assertTrue(crop.getName(), crop.getProtection().getKind() != Protection.Kind.PAYMENT);
				continue;
			}

			paidCrops++;
			assertEquals(crop.getName(), Protection.Kind.PAYMENT, crop.getProtection().getKind());
			assertEquals(crop.getName(), payment.describe(), crop.getProtection().getPayment());
			for (Payment.Requirement requirement : payment.getRequirements())
			{
				assertFalse(crop.getName(), requirement.getItem().getAcceptedIds().isEmpty());
				for (int itemId : requirement.getItem().getAcceptedIds())
				{
					assertTrue("Bad id " + itemId + " for " + crop.getName(), itemId > 0);
					PaymentInfo info = ProtectionData.paymentInfo(itemId);
					assertNotNull(crop.getName() + " payment " + itemId, info);
					assertSame(requirement.getItem(), info.getItem());
					assertTrue(crop.getName() + " is missing from the index of " + itemId, summary(info)
						.contains(crop.getName() + "=" + requirement.getQuantity()));
				}
			}
		}
		assertTrue(paidCrops > 50);
	}

	@Test
	public void paymentIdsAreValid()
	{
		assertFalse(ProtectionData.paymentItemIds().isEmpty());
		for (int itemId : ProtectionData.paymentItemIds())
		{
			assertTrue("Invalid item id " + itemId, itemId > 0);
		}
	}

	@Test
	public void unrelatedItemsAreNotPayments()
	{
		assertNull(ProtectionData.paymentInfo(ItemID.COINS));
		assertNull(ProtectionData.paymentInfo(ItemID.POTATO_SEED));
		assertNull(ProtectionData.paymentInfo(-1));
	}

	private static String also(PaymentInfo info)
	{
		assertEquals(1, info.getCrops().size());
		return Payment.describe(info.getCrops().get(0).getAlsoNeeded());
	}

	private static List<String> summary(PaymentInfo info)
	{
		List<String> summary = new ArrayList<>();
		for (PaymentInfo.ProtectedCrop crop : info.getCrops())
		{
			summary.add(crop.getCropName() + "=" + crop.getQuantity());
		}
		return summary;
	}

	private static List<PaymentItem> paymentItems()
	{
		List<PaymentItem> items = new ArrayList<>();
		for (Crop crop : Crops.ALL)
		{
			if (crop.getPayment() != null)
			{
				for (Payment.Requirement requirement : crop.getPayment().getRequirements())
				{
					if (!items.contains(requirement.getItem()))
					{
						items.add(requirement.getItem());
					}
				}
			}
		}
		return items;
	}
}
