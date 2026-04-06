package ru.netology.service;

import org.testng.Assert;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class CashBackHackerServiceTest {

    @Test
    public void shouldCalculateRemainFor900() {

        CashBackHackerService cashBackHackerService = new CashBackHackerService();

        int amount = 900;

        int expected = 100;
        int actual = cashBackHackerService.remain(amount);

        Assert.assertEquals(actual, expected);

    }

    @Test
    public void shouldCalculateRemainFor1100() {
        CashBackHackerService cashBackHackerService = new CashBackHackerService();

        int amount = 1100;

        int expected = 900;
        int actual = cashBackHackerService.remain(amount);

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void shouldCalculateRemainFor1000() {
        CashBackHackerService cashBackHackerService = new CashBackHackerService();

        int amount = 1000;

        int expected = 0;
        int actual = cashBackHackerService.remain(amount);

        Assert.assertEquals(actual, expected);
    }
}