package com.university.library.domain.model;
import java.math.*; import java.util.*;
public final class Money extends ValueObject {
    private final BigDecimal amount;
    private final Currency currency;
    public Money(BigDecimal amount, Currency currency) {
        if (amount == null || currency == null || amount.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException();
        this.amount = amount.setScale(2, RoundingMode.HALF_UP);
        this.currency = currency;
    }
    public static Money ofRubles(double amount) { return new Money(BigDecimal.valueOf(amount), Currency.getInstance("RUB")); }
    public Money add(Money other) { return new Money(amount.add(other.amount), currency); }
    public BigDecimal getAmount() { return amount; }
    @Override public boolean equals(Object o) { return this == o || (o != null && getClass() == o.getClass() && amount.compareTo(((Money) o).amount) == 0 && Objects.equals(currency, ((Money) o).currency)); }
    @Override public int hashCode() { return Objects.hash(amount.stripTrailingZeros(), currency); }
}
