package org.example.flightservice.service;

import org.example.flightservice.entity.Flight;

import java.util.List;

public interface FlightService {

    Flight save(Flight f);
    Flight findByCode(int code);
    List<Flight> findByCarrier(String carrier);
    List<Flight> findByRoute(String source, String destination);
    List<Flight> findByPriceRange(double min, double max);
    List<Flight> findAll();
    void deleteByCode(int code);

}
