package bai2.example.bai2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class MathUtilsTest {
    @Test
    void max_shouldReturnLargestNumber_whenAllAreDifferent() {
        MathUtils math = new MathUtils();
        assertEquals(3, math.max(3, 10, 5));
    }

    @Test
    void max_shouldReturnThatNumber_whenTwoNumbersAreEqualAndLargest() {
        MathUtils math = new MathUtils();
        assertEquals(10, math.max(10, 10, 3));
    }

    @Test
    void max_shouldReturnSameNumber_whenAllThreeAreEqual() {
        MathUtils math = new MathUtils();
        assertEquals(7, math.max(5, 5, 5));
    }
}
