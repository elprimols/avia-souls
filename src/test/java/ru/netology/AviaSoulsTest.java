package ru.netology;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AviaSoulsTest {

    Ticket ticket1 = new Ticket("SVO", "LED", 5000, 600, 780);
    Ticket ticket2 = new Ticket("SVO", "LED", 3000, 600, 840);
    Ticket ticket3 = new Ticket("SVO", "LED", 7000, 600, 720);
    Ticket ticket4 = new Ticket("SVO", "KZN", 2000, 600, 700);
    Ticket ticket5 = new Ticket("LED", "SVO", 4000, 600, 750);
    Ticket ticket6 = new Ticket("SVO", "LED", 5000, 800, 980);

    @Test
    void shouldCompareCheaperTicket() {
        assertTrue(ticket2.compareTo(ticket1) < 0);
    }

    @Test
    void shouldCompareMoreExpensiveTicket() {
        assertTrue(ticket3.compareTo(ticket1) > 0);
    }

    @Test
    void shouldCompareTicketsWithEqualPrices() {
        assertEquals(0, ticket1.compareTo(ticket6));
    }

    @Test
    void shouldCompareShorterFlight() {
        TicketTimeComparator comparator = new TicketTimeComparator();

        assertTrue(comparator.compare(ticket3, ticket1) < 0);
    }

    @Test
    void shouldCompareLongerFlight() {
        TicketTimeComparator comparator = new TicketTimeComparator();

        assertTrue(comparator.compare(ticket2, ticket1) > 0);
    }

    @Test
    void shouldCompareFlightsWithEqualDuration() {
        TicketTimeComparator comparator = new TicketTimeComparator();

        assertEquals(0, comparator.compare(ticket1, ticket6));
    }

    @Test
    void shouldFindAllInAdditionOrder() {
        AviaSouls manager = new AviaSouls();

        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);

        Ticket[] expected = {ticket1, ticket2, ticket3};
        Ticket[] actual = manager.findAll();

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindAllWhenEmpty() {
        AviaSouls manager = new AviaSouls();

        Ticket[] expected = {};
        Ticket[] actual = manager.findAll();

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldSearchAndSortByPrice() {
        AviaSouls manager = new AviaSouls();

        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);
        manager.add(ticket5);
        manager.add(ticket6);

        Ticket[] expected = {ticket2, ticket1, ticket6, ticket3};
        Ticket[] actual = manager.search("SVO", "LED");

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldSearchOneTicket() {
        AviaSouls manager = new AviaSouls();

        manager.add(ticket1);
        manager.add(ticket4);
        manager.add(ticket5);

        Ticket[] expected = {ticket4};
        Ticket[] actual = manager.search("SVO", "KZN");

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldSearchWhenNoTicketsMatch() {
        AviaSouls manager = new AviaSouls();

        manager.add(ticket1);
        manager.add(ticket2);

        Ticket[] expected = {};
        Ticket[] actual = manager.search("SVO", "KZN");

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldSearchWhenEmpty() {
        AviaSouls manager = new AviaSouls();

        Ticket[] expected = {};
        Ticket[] actual = manager.search("SVO", "LED");

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldSearchAndSortByDuration() {
        AviaSouls manager = new AviaSouls();
        TicketTimeComparator comparator = new TicketTimeComparator();

        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);
        manager.add(ticket5);
        manager.add(ticket6);

        Ticket[] expected = {ticket3, ticket1, ticket6, ticket2};
        Ticket[] actual = manager.searchAndSortBy(
                "SVO", "LED", comparator
        );

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldSearchAndSortOneTicket() {
        AviaSouls manager = new AviaSouls();
        TicketTimeComparator comparator = new TicketTimeComparator();

        manager.add(ticket1);
        manager.add(ticket4);
        manager.add(ticket5);

        Ticket[] expected = {ticket4};
        Ticket[] actual = manager.searchAndSortBy(
                "SVO", "KZN", comparator
        );

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldSearchAndSortWhenNoTicketsMatch() {
        AviaSouls manager = new AviaSouls();
        TicketTimeComparator comparator = new TicketTimeComparator();

        manager.add(ticket1);
        manager.add(ticket2);

        Ticket[] expected = {};
        Ticket[] actual = manager.searchAndSortBy(
                "SVO", "KZN", comparator
        );

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldSearchAndSortWhenEmpty() {
        AviaSouls manager = new AviaSouls();
        TicketTimeComparator comparator = new TicketTimeComparator();

        Ticket[] expected = {};
        Ticket[] actual = manager.searchAndSortBy(
                "SVO", "LED", comparator
        );

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldGetTicketFields() {
        assertEquals("SVO", ticket1.getFrom());
        assertEquals("LED", ticket1.getTo());
        assertEquals(5000, ticket1.getPrice());
        assertEquals(600, ticket1.getTimeFrom());
        assertEquals(780, ticket1.getTimeTo());
    }

    @Test
    void shouldEqualSameObject() {
        assertTrue(ticket1.equals(ticket1));
    }

    @Test
    void shouldEqualIdenticalTickets() {
        Ticket other = new Ticket("SVO", "LED", 5000, 600, 780);

        assertEquals(ticket1, other);
    }

    @Test
    void shouldNotEqualNull() {
        assertFalse(ticket1.equals(null));
    }

    @Test
    void shouldNotEqualDifferentClass() {
        assertFalse(ticket1.equals("Ticket"));
    }

    @Test
    void shouldNotEqualDifferentPrice() {
        Ticket other = new Ticket("SVO", "LED", 3000, 600, 780);

        assertNotEquals(ticket1, other);
    }

    @Test
    void shouldNotEqualDifferentDepartureTime() {
        Ticket other = new Ticket("SVO", "LED", 5000, 650, 780);

        assertNotEquals(ticket1, other);
    }

    @Test
    void shouldNotEqualDifferentArrivalTime() {
        Ticket other = new Ticket("SVO", "LED", 5000, 600, 800);

        assertNotEquals(ticket1, other);
    }

    @Test
    void shouldNotEqualDifferentDepartureAirport() {
        Ticket other = new Ticket("KZN", "LED", 5000, 600, 780);

        assertNotEquals(ticket1, other);
    }

    @Test
    void shouldNotEqualDifferentArrivalAirport() {
        Ticket other = new Ticket("SVO", "KZN", 5000, 600, 780);

        assertNotEquals(ticket1, other);
    }

    @Test
    void shouldHaveSameHashCode() {
        Ticket other = new Ticket("SVO", "LED", 5000, 600, 780);

        assertEquals(ticket1.hashCode(), other.hashCode());
    }
}