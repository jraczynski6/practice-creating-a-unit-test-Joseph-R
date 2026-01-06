package org.example;

import org.junit.Assert;
import org.junit.Test;

public class CalculatorTest {

// Happy Path
    @Test
    public void divide_validInput_returnsValidQuotient() {
        int result = Calculator.divide(8,2);
        Assert.assertEquals(4, result);
    }

// Edge case
    @Test
    public void divide_negativeNumbers_returnsValidQuotient() {
        int result = Calculator.divide(-8,2);
        Assert.assertEquals(-4, result);
    }

// Exception Case - I learned that you cannot run the exception first, otherwise it would stop the execution.
    @Test
    public void divide_divideByZero_throwsArithmeticException() {
        Assert.assertThrows(
          ArithmeticException.class,
                () -> Calculator.divide(10,0)
        );
    }
}
