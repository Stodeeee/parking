import org.junit.jupiter.api.Test;
import shops.*;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParkingTests {
    @Test
    public void testJustParking() {
        ParkingTime time = new ParkingTime(Duration.ZERO);
        Inspector inspector = new Inspector(new Tariff(new RegularHourPrices()));
        long sum = inspector.checkPayment(time);
        assertEquals(0, sum);
    }
    @Test
    public void testFreeBorderParking() {
        ParkingTime time = new ParkingTime(Duration.ofMinutes(15));
        Inspector inspector = new Inspector(new Tariff(new RegularHourPrices()));
        long sum = inspector.checkPayment(time);
        assertEquals(0, sum);
    }
    @Test
    public void testPaidParking() {
        ParkingTime time = new ParkingTime(Duration.ofMinutes(16));
        Inspector inspector = new Inspector(new Tariff(new RegularHourPrices()));
        long sum = inspector.checkPayment(time);
        assertEquals(100, sum);
    }
    @Test
    public void testAfterFirstHourParking() {
        ParkingTime time = new ParkingTime(Duration.ofMinutes(61));
        Inspector inspector = new Inspector(new Tariff(new RegularHourPrices()));
        long sum = inspector.checkPayment(time);
        assertEquals(195, sum);
    }
    @Test
    public void testLimitHourParking() {
        ParkingTime time = new ParkingTime(Duration.ofMinutes(660));
        Inspector inspector = new Inspector(new Tariff(new RegularHourPrices()));
        long sum = inspector.checkPayment(time);
        assertEquals(825, sum);
    }
    @Test
    public void testDailyMaxSumParking() {
        ParkingTime time = new ParkingTime(Duration.ofMinutes(1140));
        Inspector inspector = new Inspector(new Tariff(new RegularHourPrices()));
        long sum = inspector.checkPayment(time);
        assertEquals(1200, sum);
    }
    @Test
    public void testDailyParking() {
        ParkingTime time = new ParkingTime(Duration.ofMinutes(1440));
        Inspector inspector = new Inspector(new Tariff(new RegularHourPrices()));
        long sum = inspector.checkPayment(time);
        assertEquals(1200, sum);
    }
    @Test
    public void testSecondDailyMaxParking() {
        ParkingTime time = new ParkingTime(Duration.ofMinutes(2880));
        Inspector inspector = new Inspector(new Tariff(new RegularHourPrices()));
        long sum = inspector.checkPayment(time);
        assertEquals(2280, sum);
    }
    @Test
    public void testSecondsDailyParking() {
        ParkingTime time = new ParkingTime(Duration.ofMinutes(1500));
        Inspector inspector = new Inspector(new Tariff(new RegularHourPrices()));
        long sum = inspector.checkPayment(time);
        assertEquals(1300, sum);
    }
    @Test
    public void testDailyLimitPlusMinuteParking() {
        ParkingTime time = new ParkingTime(Duration.ofMinutes(2829));
        Inspector inspector = new Inspector(new Tariff(new RegularHourPrices()));
        long sum = inspector.checkPayment(time);
        assertEquals(2280, sum);
    }
    @Test
    public void testSubParking() {
        ParkingTime time = new ParkingTime(Duration.ofMinutes(30));
        Inspector subscriber = new Inspector(new Tariff(new SubscriptionHourPrices(new RegularHourPrices())));
        long sum = subscriber.checkPayment(time);
        assertEquals(90, sum);
    }
    @Test
    public void testSecSubParking() {
        ParkingTime time = new ParkingTime(Duration.ofMinutes(61));
        Inspector subscriber = new Inspector(new Tariff(new SubscriptionHourPrices(new RegularHourPrices())));
        long sum = subscriber.checkPayment(time);
        assertEquals(176, sum);
    }
}
