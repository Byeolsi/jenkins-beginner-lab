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

    @Test
    void chargesShippingBelowThreshold() {
        assertEquals(2_500, ShippingFee.feeForOrderTotal(49_999));
    }

    @Test
    void waivesShippingAtThreshold() {
        assertEquals(0, ShippingFee.feeForOrderTotal(50_000));
    }
}