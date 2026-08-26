package in.sb.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import in.sb.entities.Flight;
import in.sb.service.FlightService;

@RestController
@RequestMapping("/api/flights")
@CrossOrigin(origins = "http://localhost:5173")
public class FlightController {

    @Autowired
    private FlightService flightService;


    @GetMapping
    public List<Flight> getAllFlights() {

        return flightService.getAllFlights();
    }


    @GetMapping("/{id}")
    public Flight getFlightById(@PathVariable Integer id) {

        return flightService.getFlightById(id);
    }


    @PostMapping
    public Flight addFlight(@RequestBody Flight flight) {

        return flightService.addFlight(flight);
    }


    @PutMapping("/{id}")
    public Flight updateFlight(
            @PathVariable Integer id,
            @RequestBody Flight flight) {

        return flightService.updateFlight(id, flight);
    }


    @DeleteMapping("/{id}")
    public String deleteFlight(@PathVariable Integer id) {

        flightService.deleteFlight(id);

        return "Flight deleted successfully";
    }
}