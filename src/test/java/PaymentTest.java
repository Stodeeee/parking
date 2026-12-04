import org.junit.jupiter.api.Test;
import shops.*;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;


public class PaymentTest {
    @Test
    public void test_payment_access() {
        //Given
        ParkingTime parkingTime = new ParkingTime(Duration.ZERO);
        Inspector inspector = new Inspector(new Tariff(new RegularHourPrices()));
        Driver driver = new Driver(new Money(15,"USD"));
        //When
        boolean result = driver.isPayOff(parkingTime, inspector);
        //Then
        assertTrue(result);
    }
    @Test
    public void test_payment_failed() {
        //Given
        ParkingTime parkingTime = new ParkingTime(Duration.ofMinutes(16));
        Inspector inspector = new Inspector(new Tariff(new RegularHourPrices()));
        Driver driver = new Driver(new Money(15,"USD"));
        //When
        boolean result = driver.isPayOff(parkingTime, inspector);
        //Then
        assertFalse(result);
    }
}
