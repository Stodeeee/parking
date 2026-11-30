package shops;

import java.time.Duration;

import static shops.Tariff.calculationSum;
import static shops.Tariff.tariffForDaily;

public class Inspector {
    private final int PAID_TIME = 15;

    public long checkTimeForPayment(Duration time){
        Day d = new Day(time);
        long sum = 0;
        if (d.totalMinutes() > PAID_TIME) {
            sum = calculationSum(d) + tariffForDaily(d);
        }
        return sum;
    }
}
