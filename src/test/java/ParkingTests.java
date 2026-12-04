import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import shops.*;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParkingTests {

    @Nested
    @DisplayName("Обычный тариф: по часам")
    class RegularHourTariff{

        @ParameterizedTest(name = "{0} min-> {1}")
        @CsvSource({
                "0, 0",
                "15, 0",
                "16, 100",
                "60, 100",
                "61, 195",
                "120, 195",
                "660, 825",
                "720, 875",
                "725, 925",
                "1080, 1175"
        })
        public void test_hourly_rate_price(long timeParking, long amount){
            //Given
            ParkingTime time = new ParkingTime(Duration.ofMinutes(timeParking));
            Inspector inspector = new Inspector(new Tariff(new RegularHourPrices()));
            //When
            Money result =  inspector.checkPayment(time);
            //Then
            assertEquals(Money.dollar(amount),result);
        }
    }

    @Nested
    @DisplayName("Обычный тариф: сутки")
    class RegularDailyTariff{
        @ParameterizedTest(name = "{0} min-> {1}")
        @CsvSource({
                "1140, 1200",
                "1300, 1200",
                "1440, 1200",
                "1441, 1300",
                "1500, 1300",
                "2880, 2280",
                "2900, 2380"
        })
        public  void test_daily_rate_price(long timeParking, long amount){
            //Given
            ParkingTime time = new ParkingTime(Duration.ofMinutes(timeParking));
            Inspector inspector = new Inspector(new Tariff(new RegularHourPrices()));
            //When
            Money result =  inspector.checkPayment(time);
            //Then
            assertEquals(Money.dollar(amount), result);
        }
    }

    @Nested
    @DisplayName("Абонентский тариф")
    class SubscriptionTariff{
        @ParameterizedTest(name = "{0} min-> {1}")
        @CsvSource({
                "0, 0",
                "16, 90",
                "61, 176",
                "1440, 1200"
        })
        public  void test_hour_sub_rate_price(long timeParking, long amount){
            //Given
            ParkingTime time = new ParkingTime(Duration.ofMinutes(timeParking));
            Inspector inspector = new Inspector(new Tariff(new SubscriptionHourPrices(new RegularHourPrices())));
            //When
            Money result =  inspector.checkPayment(time);
            //Then
            assertEquals(Money.dollar(amount),result);
        }
    }
}
