import org.junit.jupiter.api.Test;
import shops.Inspector;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParkingTests {
    @Test
    public void testJustParking() {
        Duration time = Duration.ZERO;
        Inspector inspector = new Inspector();
        long sum = inspector.checkTimeForPayment(time);
        assertEquals(0, sum);
    }
    @Test
    public void testFreeBorderParking() {
        Duration time = Duration.ofMinutes(15);
        Inspector inspector = new Inspector();
        long sum = inspector.checkTimeForPayment(time);
        assertEquals(0, sum);
    }
    @Test
    public void testPaidParking() {
        Duration time = Duration.ofMinutes(16);
        Inspector inspector = new Inspector();
        long sum = inspector.checkTimeForPayment(time);
        assertEquals(100, sum);
    }
    @Test
    public void testAfterFirstHourParking() {
        Duration time = Duration.ofMinutes(61);
        Inspector inspector = new Inspector();
        long sum = inspector.checkTimeForPayment(time);
        assertEquals(195, sum);
    }
    @Test
    public void testLimitHourParking() {
        Duration time = Duration.ofMinutes(660);
        Inspector inspector = new Inspector();
        long sum = inspector.checkTimeForPayment(time);
        assertEquals(825, sum);
    }
    @Test
    public void testDailyMaxSumParking() {
        Duration time = Duration.ofMinutes(1140);
        Inspector inspector = new Inspector();
        long sum = inspector.checkTimeForPayment(time);
        assertEquals(1200, sum);
    }
    @Test
    public void testDailyParking() {
        Duration time = Duration.ofMinutes(1440);
        Inspector inspector = new Inspector();
        long sum = inspector.checkTimeForPayment(time);
        assertEquals(1200, sum);
    }
    @Test
    public void testSecondDailyParking() {
        Duration time = Duration.ofMinutes(2880);
        Inspector inspector = new Inspector();
        long sum = inspector.checkTimeForPayment(time);
        assertEquals(2280, sum);
    }
    @Test
    public void testSecondsDailyParking() {
        Duration time = Duration.ofMinutes(1500);
        Inspector inspector = new Inspector();
        long sum = inspector.checkTimeForPayment(time);
        assertEquals(1300, sum);
    }
    @Test
    public void testSecondssDailyParking() {
        Duration time = Duration.ofMinutes(2820);
        Inspector inspector = new Inspector();
        long sum = inspector.checkTimeForPayment(time);
        assertEquals(2280, sum);
    }
}
