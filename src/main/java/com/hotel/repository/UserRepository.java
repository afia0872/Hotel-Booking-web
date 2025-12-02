package com.hotel.repository;

import com.hotel.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // For normal login or username-based lookup
    Optional<User> findByUsername(String username);

    // For OAuth2 login lookup (used in CustomOAuth2UserService)
    Optional<User> findByEmail(String email);
}
