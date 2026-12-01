package shops;

public class RegularHourPrices implements HourPrices {
    @Override
    public Money price(long hour) {
        return Money.dollar(Math.max(100 - 5 * (hour - 1), 50));
    }
}
