package com.app.projet2.config;

import com.app.projet2.entity.User;
import com.app.projet2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            User admin = User.builder()
                    .nom("Admin")
                    .prenom("System")
                    .email("admin@example.com")
                    .login("admin")
                    .password(passwordEncoder.encode("admin123"))
                    .isActive(true)
                    .build();

            userRepository.save(admin);
            System.out.println("========================================");
            System.out.println("Utilisateur admin créé avec succès!");
            System.out.println("Login: admin");
            System.out.println("Password: admin123");
            System.out.println("========================================");
        }
    }
}
