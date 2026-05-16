package atu.ie.ticketmaster.repository.repository;

import atu.ie.ticketmaster.repository.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
