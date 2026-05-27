package org.example.flightservice.controller;

import org.example.flightservice.entity.Flight;
import org.example.flightservice.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/flights")
public class FlightController {

    @Autowired
    private FlightService service;

    @PostMapping
    public ResponseEntity<Flight> addFlight(@RequestBody Flight flight) {
        Flight resp = service.save(flight);
        return new ResponseEntity<>(resp, HttpStatus.CREATED);
    }

    @GetMapping("/flight/{code}")
    public ResponseEntity<Flight> getFlightByCode(@PathVariable int code) {
        Flight resp = service.findByCode(code);
        return new ResponseEntity<Flight>(resp, HttpStatus.FOUND);
    }

    @GetMapping("/carrier/{carrier}")
    public ResponseEntity<List<Flight>> getFlightByCode(@PathVariable String carrier) {
        List<Flight> resp = service.findByCarrier(carrier);
        return new ResponseEntity<List<Flight>>(resp, HttpStatus.FOUND);
    }

    @GetMapping("/route")
    public ResponseEntity<List<Flight>> getFlightByRoute(@RequestParam String source, @RequestParam String destination) {
        List<Flight> resp = service.findByRoute(source, destination);
        return new ResponseEntity<List<Flight>>(resp, HttpStatus.FOUND);
    }

    @GetMapping("/price")
    public ResponseEntity<List<Flight>> getFlightByPriceRange(@RequestParam double min, @RequestParam double max) {
        List<Flight> resp = service.findByPriceRange(min, max);
        return new ResponseEntity<List<Flight>>(resp, HttpStatus.FOUND);
    }

    @GetMapping
    public ResponseEntity<List<Flight>> getAllFlights() {
        List<Flight> resp = service.findAll();
        return new ResponseEntity<List<Flight>>(resp, HttpStatus.FOUND);
    }



}
