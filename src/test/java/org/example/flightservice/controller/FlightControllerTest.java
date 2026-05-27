package org.example.flightservice.controller;

import org.example.flightservice.entity.Flight;
import org.example.flightservice.service.FlightService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FlightControllerTest {

    @Mock
    FlightService service;

    @InjectMocks
    FlightController controller;

    Flight flight = new Flight(
            101,
            "Indigo",
            "Delhi",
            "Mumbai",
            4500
    );

    @Test
    void addFlight() {

        when(service.save(flight)).thenReturn(flight);

        assertEquals(
                101,
                controller.addFlight(flight).getBody().getCode()
        );
    }

    @Test
    void getFlightByCode() {

        when(service.findByCode(101)).thenReturn(flight);

        assertEquals(
                "Indigo",
                controller.getFlightByCode(101)
                        .getBody()
                        .getCarrier()
        );
    }

    @Test
    void getFlightByCarrier() {

        when(service.findByCarrier("Indigo"))
                .thenReturn(List.of(flight));

        assertEquals(
                1,
                controller.getFlightByCode("Indigo")
                        .getBody()
                        .size()
        );
    }

    @Test
    void getFlightByRoute() {

        when(service.findByRoute("Delhi", "Mumbai"))
                .thenReturn(List.of(flight));

        assertEquals(
                1,
                controller.getFlightByRoute("Delhi", "Mumbai")
                        .getBody()
                        .size()
        );
    }

    @Test
    void getFlightByPriceRange() {

        when(service.findByPriceRange(4000, 5000))
                .thenReturn(List.of(flight));

        assertEquals(
                1,
                controller.getFlightByPriceRange(4000, 5000)
                        .getBody()
                        .size()
        );
    }

    @Test
    void getAllFlights() {

        when(service.findAll())
                .thenReturn(List.of(flight));

        assertEquals(
                1,
                controller.getAllFlights()
                        .getBody()
                        .size()
        );
    }
}