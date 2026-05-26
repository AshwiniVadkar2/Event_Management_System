package com.cdac.controller;

import com.cdac.model.User;
import com.cdac.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {

    @Autowired private UserService userService;

    @GetMapping("/")
    public String loginPage(HttpSession session,
                            @RequestParam(required = false) String registered,
                            Model model) {
        if (session.getAttribute("userId") != null) return "redirect:/events";
        if ("true".equals(registered)) {
            model.addAttribute("success", "Registration successful! Please log in.");
        }
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(HttpSession session, Model model) {
        if (session.getAttribute("userId") != null) return "redirect:/events";
        if (!model.containsAttribute("user")) {
            model.addAttribute("user", new User());
        }
        return "register";
    }

    @PostMapping("/saveUser")
    public String saveUser(@ModelAttribute User user, Model model) {
        String result = userService.registerUser(user);
        switch (result) {
            case "SUCCESS":
                return "redirect:/?registered=true";
            case "USERNAME_EXISTS":
                model.addAttribute("error", "Username is already taken. Please choose another.");
                break;
            case "EMAIL_EXISTS":
                model.addAttribute("error", "This email is already registered.");
                break;
            case "PASSWORD_MISMATCH":
                model.addAttribute("error", "Passwords do not match. Please try again.");
                break;
            default:
                model.addAttribute("error", "All fields are required.");
        }
        // Return form with user data preserved
        model.addAttribute("user", user);
        return "register";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        User user = userService.loginUser(username, password);
        if (user != null) {
            session.setAttribute("userId", user.getId());
            session.setAttribute("username", user.getUsername());
            return "redirect:/events";
        }
        model.addAttribute("error", "Invalid username or password.");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
