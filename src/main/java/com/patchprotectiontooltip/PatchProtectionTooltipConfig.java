package com.patchprotectiontooltip;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Keybind;

@ConfigGroup("patchprotectiontooltip")
public interface PatchProtectionTooltipConfig extends Config
{
	@ConfigSection(
		name = "Show tooltip in",
		description = "Where the tooltip appears",
		position = 0
	)
	String locationsSection = "locations";

	@ConfigSection(
		name = "Content",
		description = "What the tooltip shows",
		position = 1
	)
	String contentSection = "content";

	@ConfigSection(
		name = "Hotkey",
		description = "Only show the tooltip while a key is held",
		position = 2
	)
	String hotkeySection = "hotkey";

	@ConfigItem(
		keyName = "showInInventory",
		name = "Inventory",
		description = "Show the tooltip on items in your inventory",
		section = locationsSection,
		position = 0
	)
	default boolean showInInventory()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showInBank",
		name = "Bank",
		description = "Show the tooltip on items in the bank and on the inventory shown beside it",
		section = locationsSection,
		position = 1
	)
	default boolean showInBank()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showOnPlaceholders",
		name = "Bank placeholders",
		description = "Show the tooltip on bank placeholders (requires the Bank option)",
		section = locationsSection,
		position = 2
	)
	default boolean showOnPlaceholders()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showInSeedVault",
		name = "Seed vault",
		description = "Show the tooltip on items in the seed vault and its deposit interface",
		section = locationsSection,
		position = 3
	)
	default boolean showInSeedVault()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showInSeedBox",
		name = "Seed box",
		description = "Show the tooltip on seeds in the seed box",
		section = locationsSection,
		position = 4
	)
	default boolean showInSeedBox()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showInGroupStorage",
		name = "Group storage",
		description = "Show the tooltip on items in group storage",
		section = locationsSection,
		position = 5
	)
	default boolean showInGroupStorage()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showWithoutPayment",
		name = "Crops without a payment",
		description = "Also show a tooltip for crops that cannot be paid for:<br>"
			+ "herbs, flowers and mushrooms cannot be protected, anima seeds, hespori, crystal trees and "
			+ "poison ivy are immune to disease, and grapes are protected for free",
		section = contentSection,
		position = 0
	)
	default boolean showWithoutPayment()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showProtectedCrops",
		name = "What payment items protect",
		description = "Also show a tooltip on the items a farmer accepts as payment (such as full sacks of cabbages),<br>"
			+ "listing the crops they protect. Partly filled sacks and baskets, and the produce that goes in them, "
			+ "show a reminder that farmers need a full one",
		section = contentSection,
		position = 1
	)
	default boolean showProtectedCrops()
	{
		return true;
	}

	@ConfigItem(
		keyName = "colourByInventory",
		name = "Colour by what you're carrying",
		description = "Colour payments by how many of them are in your inventory (noted items included):<br>"
			+ "green if you have enough, yellow if you have some but not enough, red if you have none",
		section = contentSection,
		position = 2
	)
	default boolean colourByInventory()
	{
		return true;
	}

	@ConfigItem(
		keyName = "useHotkey",
		name = "Require hotkey",
		description = "Only show the tooltip while the hotkey below is held. If no hotkey is set, the tooltip is never shown",
		section = hotkeySection,
		position = 0
	)
	default boolean useHotkey()
	{
		return false;
	}

	@ConfigItem(
		keyName = "hotkey",
		name = "Hotkey",
		description = "The key to hold to show the tooltip",
		section = hotkeySection,
		position = 1
	)
	default Keybind hotkey()
	{
		return Keybind.NOT_SET;
	}
}
