package com.eniso;

import com.eniso.hello_world.service.CalculatorService;
import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class DivisionTest {

    CalculatorService service = new CalculatorService();

    @Test
    public void Test() {
        assertEquals(4.0, service.division(4, 1), 0.0);          // 4 / 1 = 4.0
        assertEquals(200.0, service.division(200, 1), 0.0);      // 200 / 1 = 200.0
    }

    @Test(expected = IllegalArgumentException.class)
    public void divisionByZeroShouldThrow() {
        service.division(5, 0); // désormais lève IllegalArgumentException
    }
}
