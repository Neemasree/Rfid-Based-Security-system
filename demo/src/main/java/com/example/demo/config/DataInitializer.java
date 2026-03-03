package com.example.demo.config;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Check if an admin user already exists to avoid creating duplicates
        if (userRepository.findByUsername("admin").isEmpty()) {
            User adminUser = new User();
            adminUser.setName("Administrator");
            adminUser.setUsername("admin");
            adminUser.setPassword(passwordEncoder.encode("admin")); // Set a default password
            adminUser.setDepartment("IT");
            adminUser.setRoles("ROLE_ADMIN,ROLE_USER"); // Assign admin and user roles
            userRepository.save(adminUser);
        }
    }
}