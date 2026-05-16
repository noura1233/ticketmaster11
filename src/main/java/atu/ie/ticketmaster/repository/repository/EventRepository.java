package atu.ie.ticketmaster.repository.repository;

import atu.ie.ticketmaster.repository.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}