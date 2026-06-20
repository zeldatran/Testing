package unittest.example.unittest;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class CalculatorTest {
    
    @Test
    void add_shouldReturnSumOfTwoPositiveNumbers() {
        Calculator calc = new Calculator();
        assertEquals(8, calc.add(4, 5));
    }

    @Test
    void add_shouldReturnSumOfTwoNegativeNumbers() {
        Calculator calc = new Calculator();
        assertEquals(-10, calc.add(-5, -6));
    }

    @Test
    void add_shouldReturnCorrectResultWhenAddingPositiveAndNegative() {
        Calculator calc = new Calculator();
        assertEquals(4, calc.add(7, -3));
    }

    @Test
    void add_shouldReturnSameNumberWhenAddingZero() {
        Calculator calc = new Calculator();
        assertEquals(7, calc.add(0, 7));
    }
}
