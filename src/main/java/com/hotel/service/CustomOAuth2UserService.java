package com.hotel.service;

import com.hotel.model.User;
import com.hotel.repository.UserRepository;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Custom service to load and process OAuth2 user information after a successful social login.
 * This handles registering new users and finding existing ones based on the email provided by the social provider.
 */
@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final UserRepository userRepository;

    public CustomOAuth2UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        // Load the default user details provided by Spring
        OAuth2User oauth2User = super.loadUser(userRequest);

        // Get unique identifiers from the provider data
        String registrationId = userRequest.getClientRegistration().getRegistrationId();
        String email = oauth2User.getAttribute("email");
        String name = oauth2User.getAttribute("name");

        if (email == null) {
            // For providers that don't always provide email, you need a different unique identifier
            // We throw an exception for simplicity, but in production, you might ask the user for their email.
            throw new OAuth2AuthenticationException("OAuth2 provider (" + registrationId + ") did not return an email address.");
        }

        // 1. Check if user already exists in your database by email
        Optional<User> userOptional = userRepository.findByEmail(email);

        if (userOptional.isEmpty()) {
            // New user: Register them in the database
            registerNewOAuthUser(email, name, registrationId);
        }

        // Return the standard OAuth2User for Spring Security to complete the login
        return oauth2User;
    }

    /**
     * Registers a new User entity based on the OAuth provider data.
     */
    private void registerNewOAuthUser(String email, String name, String registrationId) {
        User user = new User();
        user.setEmail(email);

        // Generate a unique username, often using a prefix to distinguish OAuth users
        String baseUsername = (name != null ? name.replaceAll("\\s+", "_") : registrationId) + "_" + System.currentTimeMillis();
        user.setUsername(baseUsername);

        // Set password to a secure placeholder as they login via OAuth, not password
        user.setPassword("{oauth_registered}");

        userRepository.save(user);
    }
}
