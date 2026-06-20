package com.example1.exe1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MathUtilTest {

    MathUtil util = new MathUtil();

    @Test
    public void test1() {
        assertEquals(2, util.sum(1,1));
    }

    @Test
    public void test2() {
        assertEquals(3, util.sum(1,1));
    }

    @Test
    public void test3() {
        assertEquals(3, util.sum(1,2));
    }
}