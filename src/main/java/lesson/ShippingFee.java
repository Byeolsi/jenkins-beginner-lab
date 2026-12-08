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

    public static int feeForOrderTotal(int orderTotal) {
        if (orderTotal < 0) {
            throw new IllegalArgumentException("orderTotal must not be negative");
        }
        return orderTotal >= 50_000 ? 0 : standardFee();
    }
}