package ru.netology.unit;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CashBackServiceTest {
    @Test
    public void sholdReturn100IfAmount900() {
        CashBackService service = new CashBackService();

        int amount = 900;
        int actual = service.remain(amount);

        int expected = 100;
        assertEquals(expected, actual);
    }

    @Test
    public void sholdReturn1IfAmount999() {
        CashBackService service = new CashBackService();

        int amount = 999;
        int actual = service.remain(amount);

        int expected = 1;
        assertEquals(expected, actual);
    }

    @Test
    public void sholdReturn0IfAmount1000() {
        CashBackService service = new CashBackService();

        int amount = 1000;
        int actual = service.remain(amount);

        int expected = 0;
        assertEquals(expected, actual);
    }

}