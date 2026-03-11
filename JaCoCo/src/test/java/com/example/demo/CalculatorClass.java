package com.example.demo;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void testAdd() {
        calculator c = new calculator();
        assertEquals(5, c.add(2,3));
    }

    @Test
    void testDivide() {
        calculator c = new calculator();
        assertEquals(2, c.divide(4,2));
    }
}
