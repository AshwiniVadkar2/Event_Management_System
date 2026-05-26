package com.cdac.service;

import com.cdac.model.User;
import com.cdac.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired private UserRepository userRepo;
    @Autowired private BCryptPasswordEncoder passwordEncoder;

    /**
     * Returns "SUCCESS", "USERNAME_EXISTS", "EMAIL_EXISTS", or "PASSWORD_MISMATCH".
     */
    public String registerUser(User user) {
        if (user.getUsername() == null || user.getUsername().isBlank()) return "INVALID_INPUT";
        if (user.getEmail() == null || user.getEmail().isBlank()) return "INVALID_INPUT";
        if (user.getPassword() == null || user.getPassword().isBlank()) return "INVALID_INPUT";

        if (user.getConfirmPassword() == null || !user.getPassword().equals(user.getConfirmPassword())) {
            return "PASSWORD_MISMATCH";
        }
        if (userRepo.existsByUsername(user.getUsername())) return "USERNAME_EXISTS";
        if (userRepo.existsByEmail(user.getEmail())) return "EMAIL_EXISTS";

        user.setRole("USER");
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepo.save(user);
        return "SUCCESS";
    }

    public User loginUser(String username, String password) {
        if (username == null || password == null) return null;
        return userRepo.findByUsername(username)
                .filter(u -> passwordEncoder.matches(password, u.getPassword()))
                .orElse(null);
    }
}
