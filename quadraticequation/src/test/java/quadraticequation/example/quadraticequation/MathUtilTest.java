package quadraticequation.example.quadraticequation;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

public class MathUtilTest {
    MathUtil util = new MathUtil();

    @Test
    void test1() {
        assertArrayEquals(new double[] { -1 },
                util.QuadraticEquation(1, -3, 2));
    }

    @Test
    void test2() {
        assertArrayEquals(new double[] { -1 },
                util.QuadraticEquation(1, 2, -3));
    }

    @Test
    void test3() {
        assertArrayEquals(new double[] { 2.0 },
                util.QuadraticEquation(1, -2, 1));
    }

    @Test
    void test4() {
        assertArrayEquals(new double[] { 1.0, 2.0 },
                util.QuadraticEquation(1, -3, 2));
    }
}
