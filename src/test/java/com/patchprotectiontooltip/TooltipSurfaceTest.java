package com.patchprotectiontooltip;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import net.runelite.api.gameval.InterfaceID;
import org.junit.Test;

public class TooltipSurfaceTest
{
	@Test
	public void interfacesMapToSurfaces()
	{
		assertEquals(TooltipSurface.INVENTORY, TooltipSurface.fromInterfaceGroup(InterfaceID.INVENTORY));
		assertEquals(TooltipSurface.BANK, TooltipSurface.fromInterfaceGroup(InterfaceID.BANKMAIN));
		assertEquals(TooltipSurface.BANK, TooltipSurface.fromInterfaceGroup(InterfaceID.BANKSIDE));
		assertEquals(TooltipSurface.SEED_VAULT, TooltipSurface.fromInterfaceGroup(InterfaceID.SEED_VAULT));
		assertEquals(TooltipSurface.SEED_VAULT, TooltipSurface.fromInterfaceGroup(InterfaceID.SEED_VAULT_DEPOSIT));
		assertEquals(TooltipSurface.SEED_BOX, TooltipSurface.fromInterfaceGroup(InterfaceID.HOSIDIUS_SEEDBOX));
		assertEquals(TooltipSurface.GROUP_STORAGE, TooltipSurface.fromInterfaceGroup(InterfaceID.SHARED_BANK));
		assertEquals(TooltipSurface.GROUP_STORAGE, TooltipSurface.fromInterfaceGroup(InterfaceID.SHARED_BANK_SIDE));
		assertEquals(TooltipSurface.GROUP_STORAGE, TooltipSurface.fromInterfaceGroup(InterfaceID.GIM_SIDEPANEL));
	}

	@Test
	public void otherInterfacesHaveNoSurface()
	{
		assertNull(TooltipSurface.fromInterfaceGroup(0));
		assertNull(TooltipSurface.fromInterfaceGroup(InterfaceID.EQUIPMENT));
	}
}
