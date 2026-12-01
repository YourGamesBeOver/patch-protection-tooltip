package com.patchprotectiontooltip;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import org.junit.Test;

/**
 * Guards the seed tooltips against changes: seed-tooltips.golden holds, for every seed, seedling, sapling and
 * fragment, the exact tooltip text (colour tags included) the plugin showed before payment items got tooltips.
 */
public class SeedTooltipRegressionTest
{
	@Test
	public void seedTooltipsAreUnchanged() throws IOException
	{
		Map<Integer, String> expected = readGolden();

		assertEquals("The set of farming items changed", expected.keySet(), ProtectionData.itemIds());
		for (Map.Entry<Integer, String> entry : expected.entrySet())
		{
			Protection protection = ProtectionData.forItem(entry.getKey());
			assertNotNull(protection);
			assertEquals("Tooltip for item " + entry.getKey(), entry.getValue(),
				ProtectionTooltipText.format(protection, null));
			assertEquals("Tooltip for item " + entry.getKey(), entry.getValue(),
				ProtectionTooltipText.forItem(entry.getKey(), true, true, null));
		}
	}

	private static Map<Integer, String> readGolden() throws IOException
	{
		Map<Integer, String> golden = new HashMap<>();
		try (InputStream in = SeedTooltipRegressionTest.class.getResourceAsStream("/seed-tooltips.golden");
			BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8)))
		{
			String line;
			while ((line = reader.readLine()) != null)
			{
				int tab = line.indexOf('\t');
				assertTrue("Bad golden line: " + line, tab > 0);
				golden.put(Integer.valueOf(line.substring(0, tab)), line.substring(tab + 1));
			}
		}
		return golden;
	}
}
