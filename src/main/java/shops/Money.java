package shops;

import java.util.Objects;

public class Money {
    private final long amount;
    private final String currency;
    public Money(long amount, String currency)
        {this.amount = amount;
        this.currency = currency;}

    public Money plus(Money other) {
        return new Money(this.amount + other.amount, this.currency);
    }
    public Money times(double multiplier){
        return new Money(Math.round(amount * multiplier), currency);
    }
    public Money min(Money other) {
        return new Money(Math.min(amount, other.amount), currency);
    }
    public static Money dollar(long amount) {
        return new Money(amount, "USD");
    }

    public boolean enough(Money other) {
        return  amount >= other.amount;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Money money = (Money) object;
        return amount == money.amount && Objects.equals(currency, money.currency);
    }
    @Override
    public int hashCode() {
        return Objects.hash(amount, currency);
    }
}
