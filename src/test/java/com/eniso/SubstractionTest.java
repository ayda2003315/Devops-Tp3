package com.eniso;

import com.eniso.hello_world.service.CalculatorService;
import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class SubstractionTest {

    CalculatorService service = new CalculatorService();

    @Test
    public void Test() {
        assertEquals(0.0, service.substraction(1, 1), 0.0);     // 1 - 1 = 0.0
        assertEquals(199.0, service.substraction(200, 1), 0.0); // 200 - 1 = 199.0 (corrigé)
    }
}
