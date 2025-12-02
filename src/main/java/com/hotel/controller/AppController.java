package com.hotel.controller;

import com.hotel.model.User;
import com.hotel.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // Import the Model class
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Controller
public class AppController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AppController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Handles the GET request for the sign-in page
    @GetMapping("/signin")
    public String showSignInPage() {
        return "signin"; // This returns the signin.html template
    }

    // Modify or add a root mapping
    @GetMapping("/")
    public String redirectToWelcomeOrLogin() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        // If user is authenticated and not an anonymous user, redirect to welcome
        if (authentication != null && authentication.isAuthenticated() && !(authentication.getPrincipal() instanceof String && authentication.getPrincipal().equals("anonymousUser"))) {
            return "redirect:/welcome";
        }
        return "redirect:/signin"; // Otherwise, go to login
    }

    // Handles the GET request for the sign-up page
    @GetMapping("/signup")
    public String showSignUpPage(Model model) { // Add Model as a parameter
        model.addAttribute("user", new User()); // Add the user object to the model
        return "signup"; // This returns the signup.html template
    }

    // Handles the form submission from the sign-up page
    @PostMapping("/signup")
    public String registerUser(@ModelAttribute User user) {
        // Encodes the password before saving it to the database
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "redirect:/signin?registered"; // Redirects to the sign-in page after registration
    }

    // Welcome Page (for logged-in users) - Correctly placed outside other methods
    @GetMapping("/welcome")
    public String showWelcomePage() {
        return "welcome"; // Corresponds to welcome.html
    }
}