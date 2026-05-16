package atu.ie.userservice.model.repository;

import atu.ie.userservice.model.model.User; // ← fixed
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}