package com.patchprotectiontooltip;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class PatchProtectionTooltipOverlayTest
{
	@Test
	public void interfaceButtonsAreRecognised()
	{
		assertTrue(PatchProtectionTooltipOverlay.isInterfaceButton("", "Withdraw-1", 3));
		assertTrue(PatchProtectionTooltipOverlay.isInterfaceButton(null, "Withdraw-1", 3));
		assertTrue(PatchProtectionTooltipOverlay.isInterfaceButton("Tab", "View tab", 3));
		assertTrue(PatchProtectionTooltipOverlay.isInterfaceButton("Potato seed", "Use", -1));
		assertFalse(PatchProtectionTooltipOverlay.isInterfaceButton("Potato seed", "Use", 3));
	}
}
