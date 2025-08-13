package Pratice1;

import org.junit.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.Assert.assertEquals;

public class SimpleCalculatorTest {
    @Test
    @DisplayName("Test Add(int firstOperand, int secondOperand)")
    public void testAdd(){
        int firstOperand=10;
        int secondOperand=20;
        int result = SimpleCalculator.Add(firstOperand,secondOperand);
        int expected=30;
        assertEquals(expected, result);
    }
    @Test
    @DisplayName("Test Sub(int firstOperand, int secondOperand)")
    public void testSub(){
        int firstOperand=20;
        int secondOperand=10;
        int result = SimpleCalculator.Subtract(firstOperand,secondOperand);
        int expected=10;
        assertEquals(expected, result);
    }
}
