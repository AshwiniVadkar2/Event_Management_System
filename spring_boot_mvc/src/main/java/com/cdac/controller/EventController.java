package com.cdac.controller;

import com.cdac.service.EventService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class EventController {

    @Autowired private EventService eventService;

    @GetMapping("/events")
    public String eventsPage(HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) return "redirect:/";

        model.addAttribute("events", eventService.getAllEvents());
        model.addAttribute("bookedEventIds", eventService.getBookedEventIds(userId));
        model.addAttribute("username", session.getAttribute("username"));
        return "events";
    }

    @PostMapping("/bookEvent/{eventId}")
    public String bookEvent(@PathVariable Long eventId,
                            HttpSession session,
                            RedirectAttributes redirectAttrs) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) return "redirect:/";

        String result = eventService.bookEvent(userId, eventId);
        if ("SUCCESS".equals(result)) {
            redirectAttrs.addFlashAttribute("success", "Event booked successfully!");
        } else if ("ALREADY_BOOKED".equals(result)) {
            redirectAttrs.addFlashAttribute("error", "You have already booked this event.");
        } else {
            redirectAttrs.addFlashAttribute("error", "Event not found.");
        }
        return "redirect:/events";
    }
}
