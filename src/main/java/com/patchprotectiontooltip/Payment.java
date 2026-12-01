package com.patchprotectiontooltip;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Everything a farmer asks for to protect one crop: one or more items, each with a quantity.
 */
final class Payment
{
	static final class Requirement
	{
		private final PaymentItem item;
		private final int quantity;

		private Requirement(PaymentItem item, int quantity)
		{
			this.item = Objects.requireNonNull(item, "item");
			if (quantity <= 0)
			{
				throw new IllegalArgumentException("quantity must be positive");
			}
			this.quantity = quantity;
		}

		PaymentItem getItem()
		{
			return item;
		}

		int getQuantity()
		{
			return quantity;
		}

		String describe()
		{
			return item.describe(quantity);
		}
	}

	private final List<Requirement> requirements;

	private Payment(List<Requirement> requirements)
	{
		this.requirements = Collections.unmodifiableList(requirements);
	}

	static Payment of(int quantity, PaymentItem item)
	{
		List<Requirement> requirements = new ArrayList<>();
		requirements.add(new Requirement(item, quantity));
		return new Payment(requirements);
	}

	/**
	 * @return a payment that additionally requires the given item
	 */
	Payment and(int quantity, PaymentItem item)
	{
		List<Requirement> combined = new ArrayList<>(requirements);
		combined.add(new Requirement(item, quantity));
		return new Payment(combined);
	}

	List<Requirement> getRequirements()
	{
		return requirements;
	}

	/**
	 * @return the payment as a sentence fragment, e.g. "5 monkey nuts, 1 monkey bar and 1 ground tooth"
	 */
	String describe()
	{
		return describe(requirements);
	}

	/**
	 * @return the requirements as a sentence fragment, e.g. "5 monkey nuts, 1 monkey bar and 1 ground tooth"
	 */
	static String describe(List<Requirement> requirements)
	{
		StringBuilder text = new StringBuilder();
		for (int i = 0; i < requirements.size(); i++)
		{
			if (i > 0)
			{
				text.append(i == requirements.size() - 1 ? " and " : ", ");
			}
			text.append(requirements.get(i).describe());
		}
		return text.toString();
	}
}
