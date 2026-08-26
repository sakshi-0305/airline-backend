package in.sb.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sb.entities.Booking;
import in.sb.entities.Flight;
import in.sb.entities.User;
import in.sb.repositories.BookingRepository;
import in.sb.repositories.FlightRepository;
import in.sb.repositories.UserRepository;

@Service
public class BookingServiceImpl
        implements BookingService {


    @Autowired
    private BookingRepository bookingRepository;


    @Autowired
    private UserRepository userRepository;


    @Autowired
    private FlightRepository flightRepository;


    @Override
    public Booking createBooking(
            Integer userId,
            Integer flightId,
            Booking booking) {


        // Find user

        User user =
                userRepository.findById(userId)
                .orElseThrow(() ->
                    new RuntimeException(
                        "User not found"
                    ));


        // Find flight

        Flight flight =
                flightRepository.findById(flightId)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Flight not found"
                    ));


        // Check available seats

        if (booking.getPassengers()
                > flight.getSeatsAvailable()) {

            throw new RuntimeException(
                "Not enough seats available"
            );
        }


        // Calculate total price

        double totalPrice =
                flight.getPrice()
                * booking.getPassengers();


        // Set booking information

        booking.setUser(user);

        booking.setFlight(flight);

        booking.setTotalPrice(totalPrice);

        booking.setStatus("CONFIRMED");


        // Generate booking number

        booking.setBookingNumber(
                "SKY-" +
                UUID.randomUUID()
                .toString()
                .substring(0, 8)
                .toUpperCase()
        );


        // Reduce available seats

        flight.setSeatsAvailable(
            flight.getSeatsAvailable()
            - booking.getPassengers()
        );


        flightRepository.save(flight);


        // Save booking

        return bookingRepository.save(booking);
    }


    @Override
    public List<Booking> getBookingsByUser(
            Integer userId) {


        User user =
                userRepository.findById(userId)
                .orElseThrow(() ->
                    new RuntimeException(
                        "User not found"
                    ));


        return bookingRepository.findByUser(user);
    }


    @Override
    public Booking getBookingById(
            Integer id) {

        return bookingRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Booking not found"
                    ));
    }
}