
package com.rag.platform.config;

import com.rag.platform.model.Role;
import com.rag.platform.model.RoleName;
import com.rag.platform.model.User;
import com.rag.platform.repository.RoleRepository;
import com.rag.platform.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DatabaseSeed {

    @Bean
    CommandLineRunner seedDatabase(
            RoleRepository roleRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {

            // Create roles if they don't already exist
            Role researcherRole = roleRepository.findByName(RoleName.ROLE_RESEARCHER)
                    .orElseGet(() ->
                            roleRepository.save(
                                    new Role(RoleName.ROLE_RESEARCHER)
                            )
                    );

            Role curatorRole = roleRepository.findByName(RoleName.ROLE_CURATOR)
                    .orElseGet(() ->
                            roleRepository.save(
                                    new Role(RoleName.ROLE_CURATOR)
                            )
                    );

            Role adminRole = roleRepository.findByName(RoleName.ROLE_ADMIN)
                    .orElseGet(() ->
                            roleRepository.save(
                                    new Role(RoleName.ROLE_ADMIN)
                            )
                    );

            // Create researcher demo user
            if (!userRepository.existsByEmail("user@demo.com")) {

                User researcher = new User(
                        "Demo Researcher",
                        "user@demo.com",
                        passwordEncoder.encode("User@123")
                );

                researcher.getRoles().add(researcherRole);

                userRepository.save(researcher);
            }

            // Create curator demo user
            if (!userRepository.existsByEmail("curator@demo.com")) {

                User curator = new User(
                        "Demo Curator",
                        "curator@demo.com",
                        passwordEncoder.encode("Curator@123")
                );

                curator.getRoles().add(curatorRole);

                userRepository.save(curator);
            }

            // Create admin demo user
            if (!userRepository.existsByEmail("admin@demo.com")) {

                User admin = new User(
                        "Demo Admin",
                        "admin@demo.com",
                        passwordEncoder.encode("Admin@123")
                );

                admin.getRoles().add(adminRole);

                userRepository.save(admin);
            }

            System.out.println("========================================");
            System.out.println("Database seed completed.");
            System.out.println("Researcher: user@demo.com / User@123");
            System.out.println("Curator:    curator@demo.com / Curator@123");
            System.out.println("Admin:      admin@demo.com / Admin@123");
            System.out.println("========================================");
        };
    }
}
