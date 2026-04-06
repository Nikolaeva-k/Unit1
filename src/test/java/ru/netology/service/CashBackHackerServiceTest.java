package ru.netology.service;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


class CashBackHackerServiceTest {

    @Test
    void shouldCalculateRemainFor900() {
        CashBackHackerService cashBackHackerService = new CashBackHackerService();
        int amount = 900;

        int expected = 100;
        int actual = cashBackHackerService.remain(amount);

        assertEquals(expected, actual);
    }

    @Test
    void shouldCalculateRemainFor1100() {
        CashBackHackerService cashBackHackerService = new CashBackHackerService();
        int amount = 1100;

        int expected = 900;
        int actual = cashBackHackerService.remain(amount);

        assertEquals(expected, actual);
    }

    @Test
    void shouldCalculateRemainFor1000() {
        CashBackHackerService cashBackHackerService = new CashBackHackerService();
        int amount = 1000;

        int expected = 0;
        int actual = cashBackHackerService.remain(amount);

        assertEquals(expected, actual);
    }
}