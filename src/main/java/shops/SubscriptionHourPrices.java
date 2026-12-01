package shops;

public class SubscriptionHourPrices implements HourPrices {
    private final HourPrices basePrices;
    public SubscriptionHourPrices(HourPrices basePrices) {
        this.basePrices = basePrices;
    }


    @Override
    public Money price(long hour) {
        return basePrices.price(hour).times(0.9);
    }
}
