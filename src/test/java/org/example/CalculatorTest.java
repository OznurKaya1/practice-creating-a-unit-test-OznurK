package org.example;
import org.junit.Test;


import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    @Test
    public void testAddNum(){
        Calculator calculator =new Calculator();
        int result = calculator.addNum(6, 10);
        assertEquals(16, result);

    }
    @Test
    public void divideNum(){
        Calculator calculator = new Calculator();
        assertThrows(ArithmeticException.class, () -> calculator.divide (10, 0));
    }
    @Test
    public void subtract(){
        Calculator calculator = new Calculator();
        int result = calculator.subtract(56, -56);
        assertNotEquals(50, result);

    }
    @Test
    public void multiply(){
        Calculator calculator = new Calculator();
        int result = calculator.multiply(5, 10);
        assertEquals(50, result);
    }
}
