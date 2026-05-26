package com.cdac.controller;

import com.cdac.model.Admin;
import com.cdac.model.Event;
import com.cdac.service.AdminService;
import com.cdac.service.EventService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AdminController {

    @Autowired private AdminService adminService;
    @Autowired private EventService eventService;

    @GetMapping("/adminLogin")
    public String adminLoginPage(HttpSession session) {
        if (session.getAttribute("adminUsername") != null) return "redirect:/admin/dashboard";
        return "admin-login";
    }

    @PostMapping("/adminLogin")
    public String adminLogin(@RequestParam String username,
                             @RequestParam String password,
                             HttpSession session,
                             Model model) {
        Admin admin = adminService.loginAdmin(username, password);
        if (admin != null) {
            session.setAttribute("adminUsername", admin.getUsername());
            return "redirect:/admin/dashboard";
        }
        model.addAttribute("error", "Invalid admin credentials.");
        return "admin-login";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        if (session.getAttribute("adminUsername") == null) return "redirect:/adminLogin";
        model.addAttribute("event", new Event());
        model.addAttribute("events", eventService.getAllEvents());
        model.addAttribute("adminUsername", session.getAttribute("adminUsername"));
        return "admin";
    }

    @PostMapping("/saveEvent")
    public String saveEvent(@ModelAttribute Event event,
                            HttpSession session,
                            RedirectAttributes redirectAttrs) {
        if (session.getAttribute("adminUsername") == null) return "redirect:/adminLogin";
        eventService.saveEvent(event);
        redirectAttrs.addFlashAttribute("success", "Event \"" + event.getEventName() + "\" created successfully!");
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/admin/event/{id}/users")
    public String viewEventUsers(@PathVariable Long id,
                                 HttpSession session,
                                 Model model) {
        if (session.getAttribute("adminUsername") == null) return "redirect:/adminLogin";
        Event event = eventService.findById(id);
        if (event == null) return "redirect:/admin/dashboard";
        model.addAttribute("event", event);
        model.addAttribute("users", eventService.getUsersForEvent(id));
        model.addAttribute("adminUsername", session.getAttribute("adminUsername"));
        return "event-users";
    }

    @GetMapping("/adminLogout")
    public String adminLogout(HttpSession session) {
        session.invalidate();
        return "redirect:/adminLogin";
    }
}
