import org.junit.jupiter.api.Test;
import shops.*;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MoneyTests {

    @Test
    public void testPlusMoney() {
        Money money = new Money(5, "USD");
        Money money2 = new Money(3, "USD");
        assertEquals(new Money(8, "USD"), money.plus(money2));
    }
    @Test
    public void testTimesMoney() {
        Money money = new Money(5, "USD");
        assertEquals(new Money(10, "USD"), money.times(2));
    }
    @Test
    public void testMinMoney() {
        Money money = new Money(3, "USD");
        Money money2 = new Money(6, "USD");
        assertEquals(new Money(3, "USD"), money.min(money2));
    }
    @Test
    public void testSecSubParking() {
        ParkingTime time = new ParkingTime(Duration.ofMinutes(61));
        Inspector subscriber = new Inspector(new Tariff(new SubscriptionHourPrices(new RegularHourPrices())));
        assertEquals(Money.dollar(176), subscriber.checkPayment(time));
    }

}
