package com.patchprotectiontooltip;

import com.google.inject.Provides;
import javax.inject.Inject;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.input.KeyManager;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;
import net.runelite.client.util.HotkeyListener;

@PluginDescriptor(
	name = "Patch Protection Tooltip",
	description = "Hover a seed, seedling or sapling to see what a farmer wants as payment to protect the crop",
	tags = {"farming", "tooltip", "seed", "sapling", "patch", "payment", "protection", "farmer"}
)
public class PatchProtectionTooltipPlugin extends Plugin
{
	@Inject
	private PatchProtectionTooltipConfig config;

	@Inject
	private OverlayManager overlayManager;

	@Inject
	private KeyManager keyManager;

	@Inject
	private PatchProtectionTooltipOverlay overlay;

	private final HotkeyListener hotkeyListener = new HotkeyListener(() -> config.hotkey())
	{
		@Override
		public void hotkeyPressed()
		{
			overlay.setHotkeyHeld(true);
		}

		@Override
		public void hotkeyReleased()
		{
			overlay.setHotkeyHeld(false);
		}
	};

	@Override
	protected void startUp()
	{
		overlayManager.add(overlay);
		keyManager.registerKeyListener(hotkeyListener);
	}

	@Override
	protected void shutDown()
	{
		keyManager.unregisterKeyListener(hotkeyListener);
		overlayManager.remove(overlay);
		overlay.setHotkeyHeld(false);
	}

	@Provides
	PatchProtectionTooltipConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(PatchProtectionTooltipConfig.class);
	}
}
