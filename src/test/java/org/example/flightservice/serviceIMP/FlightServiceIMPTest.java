package org.example.flightservice.serviceIMP;

import org.example.flightservice.entity.Flight;
import org.example.flightservice.exception.FlightNotFoundException;
import org.example.flightservice.repository.FlightRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FlightServiceIMPTest {

    @Mock
    FlightRepository repo;

    @InjectMocks
    FlightServiceIMP service;

    Flight flight = new Flight(
            101,
            "Indigo",
            "Delhi",
            "Mumbai",
            4500
    );

    @Test
    void testSave() {

        when(repo.save(flight)).thenReturn(flight);

        assertEquals(
                101,
                service.save(flight).getCode()
        );
    }

    @Test
    void testFindByCode() {

        when(repo.findById(101))
                .thenReturn(Optional.of(flight));

        assertEquals(
                "Indigo",
                service.findByCode(101).getCarrier()
        );
    }

    @Test
    void testFindByCode_NotFound() {

        when(repo.findById(101))
                .thenReturn(Optional.empty());

        assertThrows(
                FlightNotFoundException.class,
                () -> service.findByCode(101)
        );
    }

    @Test
    void testFindByCarrier() {

        when(repo.findByCarrier("Indigo"))
                .thenReturn(List.of(flight));

        assertEquals(
                1,
                service.findByCarrier("Indigo").size()
        );
    }

    @Test
    void testFindByRoute() {

        when(repo.findBySourceAndDestination("Delhi", "Mumbai"))
                .thenReturn(List.of(flight));

        assertEquals(
                1,
                service.findByRoute("Delhi", "Mumbai").size()
        );
    }

    @Test
    void testFindByPriceRange() {

        when(repo.findByCostBetween(4000, 5000))
                .thenReturn(List.of(flight));

        assertEquals(
                1,
                service.findByPriceRange(4000, 5000).size()
        );
    }

    @Test
    void testFindAll() {

        when(repo.findAll())
                .thenReturn(List.of(flight));

        assertEquals(
                1,
                service.findAll().size()
        );
    }
}