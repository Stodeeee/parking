package shops;

public class Tariff implements Pricing {
    private final HourPrices hourPrices;
    public Tariff(HourPrices hourPrices) {
        this.hourPrices = hourPrices;
    }

    @Override
    public Money price(ParkingTime parkingTime){
        return currentDayPrice(parkingTime).plus(fullDaysPrice(parkingTime));
    }

    private Money currentDayPrice(ParkingTime d){
        Money money = Money.dollar(0);
        for (long h = 1; h <= d.paidHours(); h++) {
            money = money.plus(hourPrices.price(h));
        }
        return money.min(dayPrice(d.currentDayNumber()));
    }

    private Money fullDaysPrice(ParkingTime days){
        Money money = Money.dollar(0);
        for(long d = 1; d <= days.fullDays(); d++){
            money = money.plus(dayPrice(d));
        }
        return money;
    }

    private Money dayPrice(long d){
        return Money.dollar(1200).times(Math.pow(0.9, d - 1));
    }
}
