package org.example.flightservice.repository;

import org.example.flightservice.entity.Flight;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
class FlightRepositoryTest {

    @Autowired
    FlightRepository repo;

    @Test
    void testFindByCarrier() {

        Flight f1 = new Flight(
                101,
                "Indigo",
                "Delhi",
                "Mumbai",
                4500
        );

        repo.save(f1);

        List<Flight> flights = repo.findByCarrier("Indigo");

        assertEquals(1, flights.size());
    }

    @Test
    void testFindBySourceAndDestination() {

        Flight f1 = new Flight(
                102,
                "AirIndia",
                "Nagpur",
                "Pune",
                3000
        );

        repo.save(f1);

        List<Flight> flights =
                repo.findBySourceAndDestination("Nagpur", "Pune");

        assertEquals(1, flights.size());
    }

    @Test
    void testFindByCostBetween() {

        Flight f1 = new Flight(
                103,
                "SpiceJet",
                "Delhi",
                "Goa",
                5000
        );

        repo.save(f1);

        List<Flight> flights =
                repo.findByCostBetween(4000, 6000);

        assertEquals(1, flights.size());
    }
}