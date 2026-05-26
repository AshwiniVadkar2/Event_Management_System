package com.cdac.config;

import com.cdac.model.Admin;
import com.cdac.model.Event;
import com.cdac.model.User;
import com.cdac.repository.AdminRepository;
import com.cdac.repository.EventRepository;
import com.cdac.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private AdminRepository adminRepo;
    @Autowired private UserRepository userRepo;
    @Autowired private EventRepository eventRepo;
    @Autowired private BCryptPasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        seedAdmin();
        seedUser();
        seedEvents();
    }

    private void seedAdmin() {
        if (!adminRepo.existsByUsername("admin")) {
            Admin admin = new Admin();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            adminRepo.save(admin);
            System.out.println(">>> Seeded admin account: admin / admin123");
        }
    }

    private void seedUser() {
        if (!userRepo.existsByUsername("testuser")) {
            User user = new User();
            user.setUsername("testuser");
            user.setEmail("testuser@example.com");
            user.setPassword(passwordEncoder.encode("test123"));
            user.setRole("USER");
            userRepo.save(user);
            System.out.println(">>> Seeded test user: testuser / test123");
        }
    }

    private void seedEvents() {
        if (eventRepo.count() == 0) {
            Event e1 = new Event();
            e1.setEventName("Tech Summit 2025");
            e1.setEventDate("2025-08-15");
            e1.setLocation("Mumbai Convention Centre");
            e1.setDetails("Annual technology summit with keynotes, workshops and networking sessions.");
            eventRepo.save(e1);

            Event e2 = new Event();
            e2.setEventName("Spring Boot Workshop");
            e2.setEventDate("2025-09-05");
            e2.setLocation("Pune IT Park, Hall B");
            e2.setDetails("Hands-on workshop covering Spring Boot 3.x, JPA, and REST APIs.");
            eventRepo.save(e2);

            Event e3 = new Event();
            e3.setEventName("Cloud & DevOps Conference");
            e3.setEventDate("2025-10-20");
            e3.setLocation("Bangalore, Prestige Tech Park");
            e3.setDetails("Two-day conference on cloud-native architecture, Kubernetes, and CI/CD pipelines.");
            eventRepo.save(e3);

            System.out.println(">>> Seeded 3 sample events");
        }
    }
}
