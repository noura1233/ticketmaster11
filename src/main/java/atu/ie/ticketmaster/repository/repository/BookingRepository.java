package atu.ie.ticketmaster.repository.repository;

import atu.ie.ticketmaster.repository.model.Booking;
import atu.ie.ticketmaster.repository.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUser(User user);

}