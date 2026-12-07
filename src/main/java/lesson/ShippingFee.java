package lesson;

public class ShippingFee {
    public static int standardFee() {
        return 2500;
    }

    public static int feeForShipments(int shipmentCount) {
        if (shipmentCount < 1) {
            throw new IllegalArgumentException("shipmentCount must be positive");
        }
        return Math.multiplyExact(standardFee(), shipmentCount);
    }
}