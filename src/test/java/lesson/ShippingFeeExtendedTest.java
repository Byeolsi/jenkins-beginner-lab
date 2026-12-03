package lesson;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ShippingFeeExtendedTest {
    @Test
    void chargesForTwoShipments() {
        assertEquals(5_000, ShippingFee.feeForShipments(2));
    }

    @Test
    void rejectsZeroShipments() {
        assertThrows(IllegalArgumentException.class,
                () -> ShippingFee.feeForShipments(0));
    }
}