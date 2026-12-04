import org.junit.jupiter.api.Test;
import shops.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MoneyTests {

    @Test
    public void testPlusMoney() {
        //Given
        Money money = new Money(5, "USD");
        Money money2 = new Money(3, "USD");
        //Then
        assertEquals(new Money(8, "USD"), money.plus(money2));
    }
    @Test
    public void testTimesMoney() {
        //Given
        Money money = new Money(5, "USD");
        //Then
        assertEquals(new Money(3, "USD"), money.times(0.5));
    }
    @Test
    public void testMinMoney() {
        //Given
        Money money = new Money(3, "USD");
        Money money2 = new Money(6, "USD");
        //Then
        assertEquals(new Money(3, "USD"), money.min(money2));
    }
}
