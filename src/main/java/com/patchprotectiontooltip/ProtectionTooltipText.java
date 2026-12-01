package com.patchprotectiontooltip;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.runelite.client.util.ColorUtil;

/**
 * Builds the text shown in the tooltip. The result uses RuneLite's tooltip markup
 * (colour tags and line breaks), so it is meant for {@code Tooltip}, not for plain text output.
 *
 * Every method takes the player's {@link InventoryCounts}, or null. Without them the text is the plain
 * orange and grey text. With them every payment is coloured by how much of it the player carries: green when it
 * is enough, yellow when there is some but not enough, red when there is none. The wording stays the same.
 */
final class ProtectionTooltipText
{
	static final Color HIGHLIGHT_COLOR = Color.ORANGE;
	static final Color TEXT_COLOR = Color.LIGHT_GRAY;

	private static final String LINE_BREAK = "</br>";

	/**
	 * How much of a payment item the player carries compared to what a farmer wants.
	 */
	private enum Supply
	{
		ENOUGH(Color.GREEN),
		SOME(Color.YELLOW),
		NONE(new Color(0xFF4040));

		private final Color color;

		Supply(Color color)
		{
			this.color = color;
		}

		static Supply of(int have, int need)
		{
			if (have >= need)
			{
				return ENOUGH;
			}
			return have > 0 ? SOME : NONE;
		}
	}

	private ProtectionTooltipText()
	{
	}

	/**
	 * @param counts what the player carries, or null to not colour anything
	 * @return the tooltip for an item, or null if there is nothing to show. An item that both grows a crop and is
	 * a payment gets both texts, one below the other.
	 */
	@Nullable
	static String forItem(
		int itemId,
		boolean showWithoutPayment,
		boolean showProtectedCrops,
		@Nullable InventoryCounts counts)
	{
		return forItem(ProtectionData.forItem(itemId), ProtectionData.paymentInfo(itemId),
			showWithoutPayment, showProtectedCrops, counts);
	}

	@Nullable
	static String forItem(
		@Nullable Protection protection,
		@Nullable PaymentInfo paymentInfo,
		boolean showWithoutPayment,
		boolean showProtectedCrops,
		@Nullable InventoryCounts counts)
	{
		List<String> sections = new ArrayList<>();
		if (protection != null && (protection.getKind() == Protection.Kind.PAYMENT || showWithoutPayment))
		{
			sections.add(format(protection, counts));
		}
		if (paymentInfo != null && showProtectedCrops)
		{
			sections.add(format(paymentInfo, counts));
		}
		return sections.isEmpty() ? null : String.join(LINE_BREAK, sections);
	}

	/**
	 * @return what hovering a seed, seedling or sapling shows
	 */
	static String format(Protection protection, @Nullable InventoryCounts counts)
	{
		switch (protection.getKind())
		{
			case PAYMENT:
				if (counts != null && !protection.getRequirements().isEmpty())
				{
					return suppliedPayment(protection.getRequirements(), counts);
				}
				return labelled("Protection:", protection.getPayment());
			case FREE:
				return labelled("Protection:", "free");
			case IMMUNE:
				return highlighted("Immune", " to disease");
			case NONE:
			default:
				return highlighted("Can't", " be protected");
		}
	}

	/**
	 * @return what hovering a payment item shows, e.g. "Protects: Tomato (2 sacks), Redberry bush (4 sacks)",
	 * plus a note when a farmer would not accept the item as it is
	 */
	static String format(PaymentInfo info, @Nullable InventoryCounts counts)
	{
		StringBuilder crops = new StringBuilder();
		for (PaymentInfo.ProtectedCrop crop : info.getCrops())
		{
			if (crops.length() > 0)
			{
				crops.append(counts == null ? ", " : colour(", ", TEXT_COLOR));
			}
			crops.append(counts == null ? plainCrop(info, crop) : suppliedCrop(info, crop, counts));
		}

		final String text = counts == null
			? labelled("Protects:", crops.toString())
			: colour("Protects:", HIGHLIGHT_COLOR) + " " + crops;
		final PaymentItem.Container container = info.getItem().getContainer();
		if (container == null || info.getStage() == PaymentInfo.Stage.ACCEPTED)
		{
			return text;
		}

		final String requirement = "farmers need a full " + container.getNoun() + " (" + container.getCapacity() + ")";
		final String label = info.getStage() == PaymentInfo.Stage.PARTIAL ? "Not full:" : "Loose:";
		return text + LINE_BREAK + labelled(label, requirement);
	}

	/**
	 * The payment of a seed with each of its items coloured, e.g.
	 * "5 monkey nuts, 1 monkey bar and 1 ground tooth".
	 */
	private static String suppliedPayment(List<Payment.Requirement> requirements, InventoryCounts counts)
	{
		StringBuilder text = new StringBuilder(colour("Protection:", HIGHLIGHT_COLOR)).append(' ');
		for (int i = 0; i < requirements.size(); i++)
		{
			if (i > 0)
			{
				text.append(colour(i == requirements.size() - 1 ? " and " : ", ", TEXT_COLOR));
			}
			text.append(suppliedRequirement(requirements.get(i), counts));
		}
		return text.toString();
	}

	private static String suppliedRequirement(Payment.Requirement requirement, InventoryCounts counts)
	{
		return colour(requirement.describe(), supply(requirement, counts).color);
	}

	private static Supply supply(Payment.Requirement requirement, InventoryCounts counts)
	{
		return Supply.of(requirement.getItem().countIn(counts), requirement.getQuantity());
	}

	private static String plainCrop(PaymentInfo info, PaymentInfo.ProtectedCrop crop)
	{
		StringBuilder text = new StringBuilder(crop.getCropName())
			.append(" (").append(info.getItem().quantityLabel(crop.getQuantity()));
		if (!crop.getAlsoNeeded().isEmpty())
		{
			text.append(", plus ").append(Payment.describe(crop.getAlsoNeeded()));
		}
		return text.append(')').toString();
	}

	/**
	 * A crop of a payment item, coloured by how much of the hovered item the player has, e.g. "Magic tree (25)".
	 * A crop that also needs other items has every item coloured on its own, and its name is green if the
	 * player has everything, red if there is nothing at all, and yellow otherwise.
	 */
	private static String suppliedCrop(PaymentInfo info, PaymentInfo.ProtectedCrop crop, InventoryCounts counts)
	{
		final Supply supply = Supply.of(info.getItem().countIn(counts), crop.getQuantity());
		final String amount = info.getItem().quantityLabel(crop.getQuantity());
		if (crop.getAlsoNeeded().isEmpty())
		{
			return colour(crop.getCropName() + " (" + amount + ")", supply.color);
		}

		boolean allEnough = supply == Supply.ENOUGH;
		boolean allNone = supply == Supply.NONE;
		StringBuilder others = new StringBuilder();
		List<Payment.Requirement> alsoNeeded = crop.getAlsoNeeded();
		for (int i = 0; i < alsoNeeded.size(); i++)
		{
			Supply otherSupply = supply(alsoNeeded.get(i), counts);
			allEnough &= otherSupply == Supply.ENOUGH;
			allNone &= otherSupply == Supply.NONE;

			if (i > 0)
			{
				others.append(colour(i == alsoNeeded.size() - 1 ? " and " : ", ", TEXT_COLOR));
			}
			others.append(suppliedRequirement(alsoNeeded.get(i), counts));
		}

		final Supply overall = allEnough ? Supply.ENOUGH : allNone ? Supply.NONE : Supply.SOME;
		return colour(crop.getCropName(), overall.color)
			+ colour(" (", TEXT_COLOR)
			+ colour(amount, supply.color)
			+ colour(", plus ", TEXT_COLOR)
			+ others
			+ colour(")", TEXT_COLOR);
	}

	private static String colour(String text, Color color)
	{
		return ColorUtil.wrapWithColorTag(text, color);
	}

	private static String labelled(String label, String value)
	{
		return colour(label, HIGHLIGHT_COLOR)
			+ " "
			+ colour(value, TEXT_COLOR);
	}

	private static String highlighted(String keyword, String rest)
	{
		return colour(keyword, HIGHLIGHT_COLOR)
			+ colour(rest, TEXT_COLOR);
	}
}
