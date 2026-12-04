package shops;

public class Inspector {
    private final Pricing pricing;

    public Inspector(Pricing pricing){
        this.pricing = pricing;
    }
    public Money checkPayment(ParkingTime parkingTime){
        if(!parkingTime.isPaid()){
            return Money.dollar(0);
        }
        return pricing.price(parkingTime);
    }
}
