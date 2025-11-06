package se.projektarbete.springsecurity;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class AppSecurityConfig {

    // Här skapas en PasswordEncoder som används för att kryptera lösenord.
    // BCrypt är ett säkert sätt att hash:a lösenord på.
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Här bestämmer jag vilka sidor som kräver inloggning och vilka som är öppna.
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // De här sidorna är öppna för alla, även om man inte är inloggad.
                        .requestMatchers("/", "/home", "/login").permitAll()
                        // Endast användare med rollen ADMIN får gå till /admin.
                        .requestMatchers("/admin").hasRole("ADMIN")
                        // Alla andra sidor kräver att man är inloggad.
                        .anyRequest().authenticated()
                )
                // Här ställs in inloggningssidan.
                .formLogin(form -> form
                        .loginPage("/login")             // pekar på login.html
                        .defaultSuccessUrl("/home", true) // skickar användaren till /home efter lyckad inloggning
                        .permitAll()
                )
                // Här tillåts alla att logga ut.
                .logout(logout -> logout.permitAll());

        return http.build();
    }
}
