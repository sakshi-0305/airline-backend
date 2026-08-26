package in.sb.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sb.entities.Flight;

public interface FlightRepository extends JpaRepository<Flight, Integer> {

    List<Flight> findAll();

    Optional<Flight> findById(Integer id);

    Flight save(Flight flight);

    void deleteById(Integer id);
}