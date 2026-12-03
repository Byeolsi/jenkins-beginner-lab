package lesson;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class ShippingFeeTest {
    @Test
    void standardFeeIs2500() {
        assertEquals(2500, ShippingFee.standardFee());
    }
}