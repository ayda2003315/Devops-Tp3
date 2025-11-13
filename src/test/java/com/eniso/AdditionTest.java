package com.eniso;

import com.eniso.hello_world.service.CalculatorService;
import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class AdditionTest {

    CalculatorService service = new CalculatorService();

    @Test
    public void Test() {
        assertEquals(4.0, service.addition(3, 1), 0.0);     // 3 + 1 = 4.0
        assertEquals(201.0, service.addition(200, 1), 0.0); // 200 + 1 = 201.0 (corrigé)
    }
}
