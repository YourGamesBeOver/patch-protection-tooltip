package com.patchprotectiontooltip;

import java.awt.Dimension;
import java.awt.Graphics2D;
import javax.annotation.Nullable;
import javax.inject.Inject;
import net.runelite.api.Client;
import net.runelite.api.ItemContainer;
import net.runelite.api.MenuEntry;
import net.runelite.api.gameval.InventoryID;
import net.runelite.api.widgets.Widget;
import net.runelite.api.widgets.WidgetUtil;
import net.runelite.client.game.ItemManager;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.tooltip.Tooltip;
import net.runelite.client.ui.overlay.tooltip.TooltipManager;

public class PatchProtectionTooltipOverlay extends Overlay
{
	private final Client client;
	private final ItemManager itemManager;
	private final TooltipManager tooltipManager;
	private final PatchProtectionTooltipConfig config;

	private volatile boolean hotkeyHeld;

	@Inject
	PatchProtectionTooltipOverlay(
		Client client,
		ItemManager itemManager,
		TooltipManager tooltipManager,
		PatchProtectionTooltipConfig config)
	{
		this.client = client;
		this.itemManager = itemManager;
		this.tooltipManager = tooltipManager;
		this.config = config;
		setPosition(OverlayPosition.DYNAMIC);
	}

	void setHotkeyHeld(boolean hotkeyHeld)
	{
		this.hotkeyHeld = hotkeyHeld;
	}

	@Override
	public Dimension render(Graphics2D graphics)
	{
		if (client.isMenuOpen() || (config.useHotkey() && !hotkeyHeld))
		{
			return null;
		}

		// The last entry is the one the game will run on left click, i.e. what is under the mouse
		final MenuEntry[] menuEntries = client.getMenu().getMenuEntries();
		if (menuEntries.length == 0)
		{
			return null;
		}

		final MenuEntry menuEntry = menuEntries[menuEntries.length - 1];
		if (isInterfaceButton(menuEntry.getTarget(), menuEntry.getOption(), menuEntry.getParam0()))
		{
			return null;
		}

		final TooltipSurface surface = TooltipSurface.fromInterfaceGroup(
			WidgetUtil.componentToInterface(menuEntry.getParam1()));
		if (surface == null || !isEnabled(surface))
		{
			return null;
		}

		// Some interfaces expose the item on the menu entry, others only on the widget
		int itemId = menuEntry.getItemId();
		String text = tooltipText(itemId);
		if (text == null)
		{
			final Widget widget = menuEntry.getWidget();
			if (widget != null)
			{
				itemId = widget.getItemId();
				text = tooltipText(itemId);
			}
		}

		if (text == null
			|| (surface == TooltipSurface.BANK && !config.showOnPlaceholders() && isPlaceholder(itemId)))
		{
			return null;
		}

		tooltipManager.add(new Tooltip(text));
		return null;
	}

	/**
	 * Menu entries without a target, "View" entries (e.g. bank tabs) and entries without
	 * an item slot are interface buttons rather than items.
	 */
	static boolean isInterfaceButton(@Nullable String target, @Nullable String option, int param0)
	{
		return target == null || target.isEmpty()
			|| (option != null && option.contains("View"))
			|| param0 < 0;
	}

	private boolean isEnabled(TooltipSurface surface)
	{
		switch (surface)
		{
			case INVENTORY:
				return config.showInInventory();
			case BANK:
				return config.showInBank();
			case SEED_VAULT:
				return config.showInSeedVault();
			case SEED_BOX:
				return config.showInSeedBox();
			case GROUP_STORAGE:
				return config.showInGroupStorage();
			default:
				return false;
		}
	}

	/**
	 * @param itemId an item id as shown on the widget, possibly noted or a bank placeholder
	 * @return the tooltip for the item, or null if there is nothing to show
	 */
	@Nullable
	private String tooltipText(int itemId)
	{
		if (itemId <= 0)
		{
			return null;
		}

		return ProtectionTooltipText.forItem(
			itemManager.canonicalize(itemId),
			config.showWithoutPayment(),
			config.showProtectedCrops(),
			config.colourByInventory() ? new CarriedItems() : null);
	}

	/**
	 * The player's inventory, read the first time it is needed so that nothing is counted for items that
	 * do not need it. Bank, seed vault and the like are not included.
	 */
	private final class CarriedItems implements InventoryCounts
	{
		private InventoryCounts counts;

		@Override
		public int count(int itemId)
		{
			if (counts == null)
			{
				final ItemContainer inventory = client.getItemContainer(InventoryID.INV);
				counts = InventoryCounts.of(inventory == null ? null : inventory.getItems(), itemManager::canonicalize);
			}
			return counts.count(itemId);
		}
	}

	private boolean isPlaceholder(int itemId)
	{
		return itemManager.getItemComposition(itemId).getPlaceholderTemplateId() != -1;
	}
}
