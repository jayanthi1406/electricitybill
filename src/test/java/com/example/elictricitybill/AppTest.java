
package com.example.elictricitybill;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    public void testBillFor100Units() {
        assertEquals(250.0, App.calculateBill(100));
    }

    @Test
    public void testBillFor150Units() {
        assertEquals(400.0, App.calculateBill(150));
    }

    @Test
    public void testBillFor200Units() {
        assertEquals(550.0, App.calculateBill(200));
    }

    @Test
    public void testBillFor250Units() {
        assertEquals(800.0, App.calculateBill(250));
    }

    @Test
    public void testBillForZeroUnits() {
        assertEquals(50.0, App.calculateBill(0));
    }

    @Test
    public void testBillForNegativeUnits() {
        assertThrows(
            IllegalArgumentException.class,
            () -> App.calculateBill(-5)
        );
    }
}
