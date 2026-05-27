package org.example.flightservice.serviceIMP;

import org.example.flightservice.entity.Flight;
import org.example.flightservice.exception.FlightNotFoundException;
import org.example.flightservice.repository.FlightRepository;
import org.example.flightservice.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightServiceIMP implements FlightService {
    @Autowired
    private FlightRepository repo;

    @Override
    public Flight save(Flight f){
        return repo.save(f);
    }

    @Override
    public Flight findByCode(int code) throws FlightNotFoundException {
        return  repo.findById(code).orElseThrow(() -> new FlightNotFoundException("Flight not found" + code));
    }

    @Override
    public List<Flight> findByCarrier(String carrier){
        return repo.findByCarrier(carrier);
    }

    @Override
    public List<Flight> findByRoute(String source, String destination){
        return repo.findBySourceAndDestination(source,destination);
    }

    @Override
    public List<Flight> findByPriceRange(double min, double max){
        return repo.findByCostBetween(min,max);
    }

    @Override
    public List<Flight> findAll(){
        return repo.findAll();
    }

    @Override
    public void deleteByCode(int code){
        repo.deleteById(code);
    }
}
