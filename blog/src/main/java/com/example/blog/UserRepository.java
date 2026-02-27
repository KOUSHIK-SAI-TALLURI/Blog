package com.example.blog;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    // removed findByUsernameAndPassword as we now use BCrypt to verify
}