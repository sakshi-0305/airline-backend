package in.sb.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sb.entities.User;

public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByEmail(String email);

}