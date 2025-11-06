package se.projektarbete.springsecurity.models;

import jakarta.persistence.*;

// Klass som representerar en användare i databasen
@Entity
@Table(name = "users")
public class AppUser {

    // Primärnyckel som autogenereras av databasen
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Användarnamn, måste vara unikt och får inte vara tomt
    @Column(nullable = false, unique = true)
    private String username;

    // Lösenord, får inte vara tomt
    @Column(nullable = false)
    private String password;

    // Roll, t.ex. "USER" eller "ADMIN"
    @Column(nullable = false)
    private String role;

    // Tom konstruktor (krävs av JPA)
    public AppUser() {}

    // Konstruktor för att skapa en användare direkt med värden
    public AppUser(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // Getters och setters för alla fält
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    // Skriver ut info om användaren (bra när man vill testa)
    @Override
    public String toString() {
        return "AppUser{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
