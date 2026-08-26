package in.sb.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sb.entities.Flight;
import in.sb.repositories.FlightRepository;

@Service
public class FlightServiceImpl implements FlightService {

    @Autowired
    private FlightRepository flightRepository;


    @Override
    public List<Flight> getAllFlights() {

        return flightRepository.findAll();
    }


    @Override
    public Flight getFlightById(Integer id) {

        return flightRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Flight not found"));
    }


    @Override
    public Flight addFlight(Flight flight) {

        return flightRepository.save(flight);
    }


    @Override
    public Flight updateFlight(Integer id, Flight flight) {

        Flight existingFlight =
                flightRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Flight not found"));

        existingFlight.setAirline(flight.getAirline());
        existingFlight.setFlightNumber(flight.getFlightNumber());
        existingFlight.setSource(flight.getSource());
        existingFlight.setDestination(flight.getDestination());
        existingFlight.setDepartureTime(flight.getDepartureTime());
        existingFlight.setArrivalTime(flight.getArrivalTime());
        existingFlight.setPrice(flight.getPrice());
        existingFlight.setSeatsAvailable(
                flight.getSeatsAvailable()
        );

        return flightRepository.save(existingFlight);
    }


    @Override
    public void deleteFlight(Integer id) {

        flightRepository.deleteById(id);
    }
}