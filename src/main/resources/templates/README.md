# Spring Security – Inloggningsprojekt

Det här projektet visar hur man kan bygga en säker inloggning i ett webbprojekt med **Spring Boot**, **Spring Security**, **Thymeleaf** och **PostgreSQL**.  
Applikationen använder olika roller för att bestämma vem som får se vad.

---

## Syfte

Syftet med projektet är att lära sig hur inloggning, lösenordshantering och användarroller fungerar i ett Java-projekt med Spring Boot.  
Jag har använt Spring Security för att skydda sidor, PostgreSQL som databas och Thymeleaf för HTML-sidorna.

---

## Funktioner

- Egen inloggningssida (`login.html`)
- Användare sparas i PostgreSQL
- Lösenord krypteras med **BCrypt**
- Roller: `ROLE_USER` och `ROLE_ADMIN`
- Endast administratörer får tillgång till adminsidan
- Möjlighet att logga ut via ett formulärgit
- Två användare skapas automatiskt när programmet startas

---

## Databas

Tabellnamn: `users`

| Kolumn | Typ | Beskrivning |
|--------|------|-------------|
| id | bigint | Primärnyckel |
| username | varchar(255) | Användarnamn |
| password | varchar(255) | Krypterat lösenord |
| role | varchar(255) | Roll, till exempel `ROLE_USER` eller `ROLE_ADMIN` |

När programmet körs första gången skapas två användare automatiskt:

| Användarnamn | Lösenord | Roll |
|---------------|-----------|------|
| Benny | 1234 | ROLE_USER |
| Admin | admin123 | ROLE_ADMIN |

---

## Viktiga filer

### SpringSecurityApplication.java
Startar hela applikationen och skapar två standardanvändare (Benny och Admin) om de inte redan finns i databasen.  
Lösenorden sparas krypterade med BCrypt.

### AppSecurityConfig.java
Här finns alla säkerhetsinställningar.  
Bestämmer vem som får gå till vilka sidor:

```java
.requestMatchers("/", "/home", "/login").permitAll()
.requestMatchers("/admin").hasRole("ADMIN")
.anyRequest().authenticated()
