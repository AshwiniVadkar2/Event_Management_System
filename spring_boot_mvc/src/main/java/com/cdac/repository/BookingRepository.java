package com.cdac.repository;

import com.cdac.model.Booking;
import com.cdac.model.Event;
import com.cdac.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    boolean existsByUserAndEvent(User user, Event event);

    List<Booking> findByEvent(Event event);

    List<Booking> findByUser(User user);
}
