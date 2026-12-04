package shops;

public class Driver {
    private final Money wallet;
    public Driver(Money wallet) {
        this.wallet = wallet;
    }
    public boolean isPayOff(ParkingTime parkingTime, Inspector inspector) {
        Money bill = inspector.checkPayment(parkingTime);
        return wallet.enough(bill);
    }
}

