package com.example.blog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DatabaseInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) {
        // Create first default user
        if (!userRepository.findByUsername("username").isPresent()) {
            User defaultUser1 = new User();
            defaultUser1.setUsername("username");
            defaultUser1.setPassword("1234");
            userRepository.save(defaultUser1);
        }

        // Create second default user
        if (!userRepository.findByUsername("admin").isPresent()) {
            User defaultUser2 = new User();
            defaultUser2.setUsername("admin");
            defaultUser2.setPassword("admin123");
            userRepository.save(defaultUser2);
        }
    }
}