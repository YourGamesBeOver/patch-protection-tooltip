package com.patchprotectiontooltip;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * What a farmer will (or will not) do to protect a crop from disease.
 */
public final class Protection
{
	public enum Kind
	{
		/** A farmer will look after the patch in exchange for a payment. */
		PAYMENT,
		/** A farmer will look after the patch without asking for anything. */
		FREE,
		/** The crop cannot catch disease, so protection is unnecessary. */
		IMMUNE,
		/** The crop cannot be protected by a farmer. */
		NONE
	}

	public static final Protection FREE = new Protection(Kind.FREE, null, Collections.<Payment.Requirement>emptyList());
	public static final Protection IMMUNE = new Protection(Kind.IMMUNE, null, Collections.<Payment.Requirement>emptyList());
	public static final Protection NONE = new Protection(Kind.NONE, null, Collections.<Payment.Requirement>emptyList());

	private final Kind kind;
	private final String payment;
	private final List<Payment.Requirement> requirements;

	private Protection(Kind kind, String payment, List<Payment.Requirement> requirements)
	{
		this.kind = kind;
		this.payment = payment;
		this.requirements = requirements;
	}

	/**
	 * @param payment what the farmer asks for, e.g. "2 buckets of compost"
	 */
	public static Protection payment(String payment)
	{
		Objects.requireNonNull(payment, "payment");
		if (payment.trim().isEmpty())
		{
			throw new IllegalArgumentException("payment must not be blank");
		}
		return new Protection(Kind.PAYMENT, payment, Collections.<Payment.Requirement>emptyList());
	}

	/**
	 * A payment that keeps track of its items, so that the tooltip can say how much of it the player has.
	 */
	static Protection payment(Payment payment)
	{
		return new Protection(Kind.PAYMENT, payment.describe(), payment.getRequirements());
	}

	public Kind getKind()
	{
		return kind;
	}

	/**
	 * @return the payment text if {@link #getKind()} is {@link Kind#PAYMENT}, otherwise null
	 */
	public String getPayment()
	{
		return payment;
	}

	/**
	 * @return the items of the payment, or nothing if this is not a payment or only its text is known
	 */
	List<Payment.Requirement> getRequirements()
	{
		return requirements;
	}

	// The requirements only add structure to the payment text, so they are not part of the identity
	@Override
	public boolean equals(Object o)
	{
		if (this == o)
		{
			return true;
		}
		if (!(o instanceof Protection))
		{
			return false;
		}
		Protection other = (Protection) o;
		return kind == other.kind && Objects.equals(payment, other.payment);
	}

	@Override
	public int hashCode()
	{
		return Objects.hash(kind, payment);
	}

	@Override
	public String toString()
	{
		return payment == null ? kind.name() : kind.name() + "(" + payment + ")";
	}
}
