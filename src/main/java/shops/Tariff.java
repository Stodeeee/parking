package shops;

import static shops.ParkingRules.PRICE_OF_DAY;
import static shops.ParkingRules.RATE_PER_DAY;

public class Tariff implements Pricing {
    private final HourPrices hourPrices;
    public Tariff(HourPrices hourPrices) {
        this.hourPrices = hourPrices;
    }

    @Override
    public Money price(ParkingTime parkingTime){
        return currentDayPrice(parkingTime).plus(fullDaysPrice(parkingTime));
    }

    private Money currentDayPrice(ParkingTime parkingTime){
        Money money = Money.dollar(0);
        for (long h = 1; h <= parkingTime.paidHours(); h++) {
            money = money.plus(hourPrices.price(h));
        }
        return money.min(dayPrice(parkingTime.currentDayNumber()));
    }

    private Money fullDaysPrice(ParkingTime parkingTime){
        Money money = Money.dollar(0);
        for(long days = 1; days <= parkingTime.fullDays(); days++){
            money = money.plus(dayPrice(days));
        }
        return money;
    }
    private Money dayPrice(long d){
        Money money = Money.dollar(PRICE_OF_DAY);
        return money.times(saleDay(d));
    }
    private double saleDay(long d){
        return Math.pow(RATE_PER_DAY, d - 1);
    }
}
