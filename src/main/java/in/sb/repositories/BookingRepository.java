package in.sb.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sb.entities.Booking;
import in.sb.entities.User;

public interface BookingRepository
        extends JpaRepository<Booking, Integer> {

    List<Booking> findByUser(User user);

}