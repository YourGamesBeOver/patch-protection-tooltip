package com.patchprotectiontooltip;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import net.runelite.api.gameval.ItemID;
import org.junit.Test;

public class ProtectionDataTest
{
	@Test
	public void itemIdsAreValid()
	{
		assertFalse(ProtectionData.itemIds().isEmpty());
		for (int itemId : ProtectionData.itemIds())
		{
			assertTrue("Invalid item id " + itemId, itemId > 0);
		}
	}

	@Test
	public void everyPaymentHasAQuantityAndAnItem()
	{
		for (int itemId : ProtectionData.itemIds())
		{
			Protection protection = ProtectionData.forItem(itemId);
			assertNotNull(protection);
			if (protection.getKind() == Protection.Kind.PAYMENT)
			{
				assertTrue("Bad payment for item " + itemId + ": " + protection.getPayment(),
					protection.getPayment().matches("\\d+ \\S.*"));
			}
			else
			{
				assertNull(protection.getPayment());
			}
		}
	}

	@Test
	public void seedsAreMappedToPayments()
	{
		assertEquals(Protection.payment("2 buckets of compost"), ProtectionData.forItem(ItemID.POTATO_SEED));
		assertEquals(Protection.payment("1 full basket of tomatoes"), ProtectionData.forItem(ItemID.ACORN));
		assertEquals(Protection.payment("25 coconuts"), ProtectionData.forItem(ItemID.MAGIC_TREE_SEED));
		assertEquals(Protection.payment("6 cadava berries"), ProtectionData.forItem(ItemID.CACTUS_SEED));
		assertEquals(Protection.payment("200 numulite"), ProtectionData.forItem(ItemID.SEAWEED_SEED));
	}

	@Test
	public void everyStageOfATreeSharesItsPayment()
	{
		Protection maple = Protection.payment("1 full basket of oranges");
		assertEquals(maple, ProtectionData.forItem(ItemID.MAPLE_SEED));
		assertEquals(maple, ProtectionData.forItem(ItemID.PLANTPOT_MAPLE_SEED));
		assertEquals(maple, ProtectionData.forItem(ItemID.PLANTPOT_MAPLE_SEED_WATERED));
		assertEquals(maple, ProtectionData.forItem(ItemID.PLANTPOT_MAPLE_SAPLING));

		Protection oak = Protection.payment("1 full basket of tomatoes");
		assertEquals(oak, ProtectionData.forItem(ItemID.PLANTPOT_ACORN));
		assertEquals(oak, ProtectionData.forItem(ItemID.PLANTPOT_ACORN_WATERED));
		assertEquals(oak, ProtectionData.forItem(ItemID.PLANTPOT_OAK_SAPLING));

		Protection palm = Protection.payment("15 papaya fruit");
		assertEquals(palm, ProtectionData.forItem(ItemID.PALM_TREE_SEED));
		assertEquals(palm, ProtectionData.forItem(ItemID.PLANTPOT_PALM_SAPLING));
	}

	@Test
	public void coralFragmentsAreMappedToPayments()
	{
		assertEquals(Protection.payment("5 giant seaweed"), ProtectionData.forItem(ItemID.CORAL_ELKHORN_FRAG));
		assertEquals(Protection.payment("5 elkhorn coral"), ProtectionData.forItem(ItemID.CORAL_PILLAR_FRAG));
		assertEquals(Protection.payment("5 pillar coral"), ProtectionData.forItem(ItemID.CORAL_UMBRAL_FRAG));
	}

	@Test
	public void herbsAndFlowersCannotBeProtected()
	{
		int[] unprotectable = {
			ItemID.GUAM_SEED, ItemID.RANARR_SEED, ItemID.TORSTOL_SEED, ItemID.HUASCA_SEED,
			ItemID.VILLAGE_RARE_TUBER,
			ItemID.MARIGOLD_SEED, ItemID.WHITE_LILY_SEED, ItemID.LIMPWURT_SEED,
			ItemID.MUSHROOM_SEED, ItemID.BELLADONNA_SEED,
		};
		for (int itemId : unprotectable)
		{
			assertEquals("Item " + itemId, Protection.NONE, ProtectionData.forItem(itemId));
		}
	}

	@Test
	public void immuneCrops()
	{
		int[] immune = {
			ItemID.KRONOS_SEED, ItemID.IASOR_SEED, ItemID.ATTAS_SEED,
			ItemID.HESPORI_SEED, ItemID.POISONIVY_BUSH_SEED,
			ItemID.CRYSTAL_TREE_SEED, ItemID.PLANTPOT_CRYSTAL_TREE_SEED,
			ItemID.PLANTPOT_CRYSTAL_TREE_SEED_WATERED, ItemID.PLANTPOT_CRYSTAL_TREE_SAPLING,
		};
		for (int itemId : immune)
		{
			assertEquals("Item " + itemId, Protection.IMMUNE, ProtectionData.forItem(itemId));
		}
	}

	@Test
	public void grapesAreFree()
	{
		assertEquals(Protection.FREE, ProtectionData.forItem(ItemID.GRAPE_SEED));
	}

	@Test
	public void otherItemsAreNotFarmingItems()
	{
		assertNull(ProtectionData.forItem(ItemID.COINS));
		assertNull(ProtectionData.forItem(ItemID.ABYSSAL_WHIP));
		assertNull(ProtectionData.forItem(-1));
	}

	@Test(expected = IllegalArgumentException.class)
	public void blankPaymentIsRejected()
	{
		Protection.payment("  ");
	}
}
