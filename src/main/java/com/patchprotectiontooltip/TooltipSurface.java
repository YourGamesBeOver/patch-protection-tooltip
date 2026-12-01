package com.patchprotectiontooltip;

import javax.annotation.Nullable;
import net.runelite.api.gameval.InterfaceID;

/**
 * The places where an item can be hovered and a tooltip may be shown.
 */
enum TooltipSurface
{
	INVENTORY,
	BANK,
	SEED_VAULT,
	SEED_BOX,
	GROUP_STORAGE;

	/**
	 * @param interfaceGroup the interface (group) id a menu entry's widget belongs to
	 * @return the matching surface, or null if tooltips are never shown there
	 */
	@Nullable
	static TooltipSurface fromInterfaceGroup(int interfaceGroup)
	{
		switch (interfaceGroup)
		{
			case InterfaceID.INVENTORY:
				return INVENTORY;
			case InterfaceID.BANKMAIN:
			case InterfaceID.BANKSIDE:
				return BANK;
			case InterfaceID.SEED_VAULT:
			case InterfaceID.SEED_VAULT_DEPOSIT:
				return SEED_VAULT;
			case InterfaceID.HOSIDIUS_SEEDBOX:
				return SEED_BOX;
			case InterfaceID.SHARED_BANK:
			case InterfaceID.SHARED_BANK_SIDE:
			case InterfaceID.GIM_SIDEPANEL:
				return GROUP_STORAGE;
			default:
				return null;
		}
	}
}
