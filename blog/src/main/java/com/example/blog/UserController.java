package com.example.blog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    // Get all users (only id, username, profilePic - no passwords)
    @GetMapping
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.ok(
            userRepository.findAll().stream().map(user -> {
                Map<String, Object> u = new java.util.HashMap<>();
                u.put("id", user.getId());
                u.put("username", user.getUsername());
                u.put("profilePic", user.getProfilePic());
                return u;
            }).toList()
        );
    }

    // Get user profile
    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable Long id) {
        return userRepository.findById(id)
                .map(user -> {
                    // never send password back
                    Map<String, Object> response = new java.util.HashMap<>();
                    response.put("id", user.getId());
                    response.put("username", user.getUsername());
                    response.put("profilePic", user.getProfilePic());
                    return ResponseEntity.ok(response);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Update username
    @PutMapping("/{id}/username")
    public ResponseEntity<?> updateUsername(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String newUsername = body.get("username");
        if (newUsername == null || newUsername.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Username cannot be empty"));
        }
        if (userRepository.findByUsername(newUsername).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Username already taken"));
        }
        return userRepository.findById(id).map(user -> {
            user.setUsername(newUsername);
            userRepository.save(user);
            return ResponseEntity.ok(Map.of("success", true, "username", newUsername));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Change password
    @PutMapping("/{id}/password")
    public ResponseEntity<?> changePassword(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String currentPassword = body.get("currentPassword");
        String newPassword = body.get("newPassword");

        if (newPassword == null || newPassword.length() < 4) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "New password must be at least 4 characters"));
        }

        return userRepository.findById(id).map(user -> {
            if (!passwordEncoder.matches(currentPassword, user.getPassword())) {
                return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Current password is incorrect"));
            }
            user.setPassword(passwordEncoder.encode(newPassword));
            userRepository.save(user);
            return ResponseEntity.ok(Map.of("success", true));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Update profile picture (base64)
    @PutMapping("/{id}/profile-pic")
    public ResponseEntity<?> updateProfilePic(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String profilePic = body.get("profilePic");
        return userRepository.findById(id).map(user -> {
            user.setProfilePic(profilePic);
            userRepository.save(user);
            return ResponseEntity.ok(Map.of("success", true));
        }).orElse(ResponseEntity.notFound().build());
    }
}