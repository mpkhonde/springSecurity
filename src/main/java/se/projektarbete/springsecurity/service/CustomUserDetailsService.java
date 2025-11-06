package se.projektarbete.springsecurity.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.User.UserBuilder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import se.projektarbete.springsecurity.repositories.UserRepository;
import se.projektarbete.springsecurity.models.AppUser;

// Den här klassen används av Spring Security för att hämta användare från databasen
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Konstruktor där vi "injicerar" UserRepository och PasswordEncoder
    public CustomUserDetailsService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Den här metoden körs automatiskt när någon försöker logga in
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("Försöker ladda användare: " + username);

        // Försöker hitta användaren i databasen med hjälp av UserRepository
        AppUser appUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Användare ej hittad: " + username));

        System.out.println("Användare hittad: " + appUser.getUsername());
        System.out.println("Hashat lösenord: " + appUser.getPassword());
        System.out.println("Roll: " + appUser.getRole());

        // Skapar ett User-objekt som Spring Security kan använda
        UserBuilder builder = User.withUsername(appUser.getUsername());
        builder.password(appUser.getPassword()); // lösenordet är redan krypterat i databasen
        builder.roles(appUser.getRole());        // t.ex. "USER" eller "ADMIN"

        // Bygger ihop användaren
        UserDetails user = builder.build();
        System.out.println("UserDetails skapad för: " + user.getUsername());

        return user;
    }
}
