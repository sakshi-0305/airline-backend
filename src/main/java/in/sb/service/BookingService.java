package in.sb.service;

import java.util.List;

import in.sb.entities.Booking;

public interface BookingService {

    Booking createBooking(
            Integer userId,
            Integer flightId,
            Booking booking
    );

    List<Booking> getBookingsByUser(
            Integer userId
    );

    Booking getBookingById(
            Integer id
    );
}