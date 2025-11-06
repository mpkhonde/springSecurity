package se.projektarbete.springsecurity.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import se.projektarbete.springsecurity.models.AppUser;

import java.util.Optional;

// Det här är ett "Repository" – en klass som sköter kommunikationen med databasen
@Repository
public interface UserRepository extends JpaRepository<AppUser, Long> {

    // Den här metoden används för att hitta en användare med ett visst användarnamn.
    // Man behöver inte skriva någon SQL själv – Spring sköter det automatiskt.
    Optional<AppUser> findByUsername(String username);
}
