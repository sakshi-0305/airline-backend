package in.sb.service;

import java.util.List;

import in.sb.entities.Flight;

public interface FlightService {

    // Get all available flights
    List<Flight> getAllFlights();

    // Get flight by ID
    Flight getFlightById(Integer id);

    // Add new flight
    Flight addFlight(Flight flight);

    // Update existing flight
    Flight updateFlight(Integer id, Flight flight);

    // Delete flight
    void deleteFlight(Integer id);
}