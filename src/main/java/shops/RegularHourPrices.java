package shops;

import static shops.ParkingRules.*;

public class RegularHourPrices implements HourPrices {

    @Override
    public Money price(long hour) {
        return Money.dollar(Math.max(PRICE_FOR_HOUR - STEP_IN_HOUR * (hour - 1), LIMIT_PRICE_IN_DAY));
    }
}
