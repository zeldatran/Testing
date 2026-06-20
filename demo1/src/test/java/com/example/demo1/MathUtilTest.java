package com.example.demo1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MathUtilTest {

    MathUtil util = new MathUtil();

    @Test
    void test1() {
        assertArrayEquals(new int[] { -1 },
                util.QuadraticEquation(0, 2, 4));
    }

    @Test
    void test2() {
        assertArrayEquals(new int[] { -1 },
                util.QuadraticEquation(1, 2, 8));
    }

    @Test
    void test3() {
        assertArrayEquals(new int[] { 1 },
                util.QuadraticEquation(1, -2, 1));
    }

    @Test
    void test4() {
        assertArrayEquals(new int[] { 2, 1 },
                util.QuadraticEquation(1, -3, 2));
    }
}