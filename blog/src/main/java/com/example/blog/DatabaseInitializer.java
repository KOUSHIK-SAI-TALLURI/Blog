package com.example.blog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DatabaseInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!userRepository.findByUsername("username").isPresent()) {
            User defaultUser1 = new User();
            defaultUser1.setUsername("username");
            defaultUser1.setPassword(passwordEncoder.encode("1234"));
            userRepository.save(defaultUser1);
        }

        if (!userRepository.findByUsername("admin").isPresent()) {
            User defaultUser2 = new User();
            defaultUser2.setUsername("admin");
            defaultUser2.setPassword(passwordEncoder.encode("admin123"));
            userRepository.save(defaultUser2);
        }
    }
}