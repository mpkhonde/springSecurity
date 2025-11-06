package se.projektarbete.springsecurity;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import se.projektarbete.springsecurity.models.AppUser;
import se.projektarbete.springsecurity.repositories.UserRepository;

@SpringBootApplication
public class SpringSecurityApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringSecurityApplication.class, args);
    }

    // Den här metoden körs automatiskt när programmet startar.
    // Här kollar jag om användarna finns, annars skapas de.
    @Bean
    CommandLineRunner init(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {

            // Skapa en vanlig användare (USER)
            if (userRepository.findByUsername("Benny").isEmpty()) {
                AppUser user = new AppUser(
                        "Benny",
                        passwordEncoder.encode("1234"), // lösenordet sparas hashat
                        "ROLE_USER" // rollnamnet måste börja med "ROLE_"
                );
                userRepository.save(user);
                System.out.println("Användaren 'Benny' har skapats med lösenordet '1234'.");
            } else {
                System.out.println("Användaren 'Benny' finns redan i databasen.");
            }

            // Skapa en admin-användare (ADMIN)
            if (userRepository.findByUsername("Admin").isEmpty()) {
                AppUser admin = new AppUser(
                        "Admin",
                        passwordEncoder.encode("admin123"),
                        "ROLE_ADMIN"
                );
                userRepository.save(admin);
                System.out.println("Admin 'Admin' har skapats med lösenordet 'admin123'.");
            } else {
                System.out.println("Admin 'Admin' finns redan i databasen.");
            }
        };
    }
}
