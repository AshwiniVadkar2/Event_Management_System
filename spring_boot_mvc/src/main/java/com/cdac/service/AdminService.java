package com.cdac.service;

import com.cdac.model.Admin;
import com.cdac.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired private AdminRepository adminRepo;
    @Autowired private BCryptPasswordEncoder passwordEncoder;

    public Admin loginAdmin(String username, String password) {
        if (username == null || password == null) return null;
        return adminRepo.findByUsername(username)
                .filter(a -> passwordEncoder.matches(password, a.getPassword()))
                .orElse(null);
    }
}
