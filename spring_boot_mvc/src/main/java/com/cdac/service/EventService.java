package com.cdac.service;

import com.cdac.model.Booking;
import com.cdac.model.Event;
import com.cdac.model.User;
import com.cdac.repository.BookingRepository;
import com.cdac.repository.EventRepository;
import com.cdac.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class EventService {

    @Autowired private EventRepository eventRepo;
    @Autowired private BookingRepository bookingRepo;
    @Autowired private UserRepository userRepo;

    public void saveEvent(Event event) {
        eventRepo.save(event);
    }

    public List<Event> getAllEvents() {
        return eventRepo.findAll();
    }

    public Event findById(Long id) {
        return eventRepo.findById(id).orElse(null);
    }

    /**
     * Returns "SUCCESS", "ALREADY_BOOKED", or "NOT_FOUND".
     */
    public String bookEvent(Long userId, Long eventId) {
        User user = userRepo.findById(userId).orElse(null);
        Event event = eventRepo.findById(eventId).orElse(null);
        if (user == null || event == null) return "NOT_FOUND";
        if (bookingRepo.existsByUserAndEvent(user, event)) return "ALREADY_BOOKED";
        bookingRepo.save(new Booking(user, event));
        return "SUCCESS";
    }

    public Set<Long> getBookedEventIds(Long userId) {
        return userRepo.findById(userId)
                .map(user -> bookingRepo.findByUser(user).stream()
                        .map(b -> b.getEvent().getId())
                        .collect(Collectors.toSet()))
                .orElse(Collections.emptySet());
    }

    public List<User> getUsersForEvent(Long eventId) {
        return eventRepo.findById(eventId)
                .map(event -> bookingRepo.findByEvent(event).stream()
                        .map(Booking::getUser)
                        .collect(Collectors.toList()))
                .orElse(Collections.emptyList());
    }
}
