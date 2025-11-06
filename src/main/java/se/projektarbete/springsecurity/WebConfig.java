package se.projektarbete.springsecurity;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// Den här klassen används för att koppla vissa URL:er direkt till vyer (HTML-sidor)
@Configuration
@EnableWebMvc
public class WebConfig implements WebMvcConfigurer {

    // Här bestämmer man vilka URL:er som ska visa vilka sidor
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // När man går till "/" visas sidan "home.html"
        registry.addViewController("/").setViewName("home");

        // När man går till "/admin" visas sidan "admin.html"
        registry.addViewController("/admin").setViewName("admin");
    }
}
