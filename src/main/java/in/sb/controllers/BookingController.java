package in.sb.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import in.sb.entities.Booking;
import in.sb.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "http://localhost:5173")
public class BookingController {


    @Autowired
    private BookingService bookingService;


    @PostMapping
    public Booking createBooking(
            @RequestParam Integer userId,
            @RequestParam Integer flightId,
            @RequestBody Booking booking) {


        return bookingService.createBooking(
                userId,
                flightId,
                booking
        );
    }


    @GetMapping("/user/{userId}")
    public List<Booking> getUserBookings(
            @PathVariable Integer userId) {


        return bookingService
                .getBookingsByUser(userId);
    }


    @GetMapping("/{id}")
    public Booking getBookingById(
            @PathVariable Integer id) {


        return bookingService
                .getBookingById(id);
    }
}