package shops;

public class Inspector {
    private final Pricing tariff;

    public Inspector(Pricing tariff){
        this.tariff = tariff;
    }
    public Money checkPayment(ParkingTime parkingTime){
        if(!parkingTime.isPaid()){
           return Money.dollar(0);
        }
        return tariff.price(parkingTime);
    }
}
