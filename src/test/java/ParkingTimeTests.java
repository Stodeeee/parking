import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import shops.ParkingTime;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class ParkingTimeTests {

    @ParameterizedTest(name = "{0} сек -> платно: {1}")
    @CsvSource({
            "0, false",
            "900, false",
            "901, false",
            "930, false",
            "959, false",
            "960, true"
    })
    public void test_is_paid_border(long seconds, boolean expected){
        //Given
        ParkingTime time = new ParkingTime(Duration.ofSeconds(seconds));
        //When
        boolean result = time.isPaid();
        //Then
        assertEquals(expected, result);
    }

    @Test
    public void test_negative_duration_is_rejected(){
        assertThrows(IllegalArgumentException.class,
                () -> new ParkingTime(Duration.ofMinutes(-1)));
    }

    @Test
    public void test_zero_duration_is_allowed(){
        assertDoesNotThrow(() -> new ParkingTime(Duration.ZERO));
    }
}