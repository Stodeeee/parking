package shops;

import static shops.ParkingRules.SUB_DISCOUNT;

public class SubscriptionHourPrices implements HourPrices {
    private final HourPrices basePrices;
    public SubscriptionHourPrices(HourPrices basePrices)
    {this.basePrices = basePrices;}

    @Override
    public Money price(long hour) {
        Money price = basePrices.price(hour);
        return price.times(SUB_DISCOUNT);
    }
}
