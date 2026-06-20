package bai3.example.bai3;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class NumberUtilsTest {
    @Test
    void isEven_shouldReturnTrue_whenNumberIsEven() {
        NumberUtils num = new NumberUtils();
        assertTrue(num.isEven(11));
    }

    @Test
    void isEven_shouldReturnFalse_whenNumberIsOdd() {
        NumberUtils num = new NumberUtils();
        assertFalse(num.isEven(16));
    }

    @Test
    void isEven_shouldReturnTrue_whenNumberIsZero() {
        NumberUtils num = new NumberUtils();
        assertTrue(num.isEven(0));
    }

    
    @Test
    void isEven_shouldReturnTrue_whenNumberIsNegativeEven() {
        NumberUtils num = new NumberUtils();
        assertTrue(num.isEven(-12));
    }


    @Test
    void isEven_shouldReturnFalse_whenNumberIsNegativeOdd() {
        NumberUtils num = new NumberUtils();
        assertFalse(num.isEven(-10));
    }
}
