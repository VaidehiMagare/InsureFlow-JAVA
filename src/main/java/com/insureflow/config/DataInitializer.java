package com.insureflow.config;

import com.insureflow.entity.User;
import com.insureflow.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner createUsers(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            if (userRepository.count() == 0) {

                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(
                        passwordEncoder.encode("admin123")
                );
                admin.setRole("ADMIN");
                admin.setEnabled(true);

                userRepository.save(admin);

                User officer = new User();
                officer.setUsername("officer");
                officer.setPassword(
                        passwordEncoder.encode("officer123")
                );
                officer.setRole("CLAIMS_OFFICER");
                officer.setEnabled(true);

                userRepository.save(officer);

                User investigator = new User();
                investigator.setUsername("investigator");
                investigator.setPassword(
                        passwordEncoder.encode("investigator123")
                );
                investigator.setRole("INVESTIGATOR");
                investigator.setEnabled(true);

                userRepository.save(investigator);
            }
        };
    }
}