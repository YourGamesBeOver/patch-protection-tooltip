package com.patchprotectiontooltip;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class PatchProtectionTooltipPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(PatchProtectionTooltipPlugin.class);
		RuneLite.main(args);
	}
}