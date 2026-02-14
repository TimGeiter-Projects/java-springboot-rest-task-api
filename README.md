# Spring Boot Task Tracker API

Ein Backend-Projekt zur Aufgabenverwaltung, entwickelt mit Java und dem Spring-Framework. Umfang: REST-Schnittstelle, Datenbankanbindung und automatisierter Dokumentation.

## Tech-Stack
* **Java 17** (OpenJDK)
* **Spring Boot 3.2.5**
* **Spring Data JPA** (Persistenzschicht)
* **H2 Database** (In-Memory Datenbank für schnelle Tests)
* **Maven** (Dependency Management)
* **Swagger/OpenAPI** (API-Dokumentation)
* **JUnit 5 & MockMvc** (Unit- & Integrationstests)

## Features
- **Vollständiges CRUD**: Erstellen, Lesen, Aktualisieren und Löschen von Tasks.
- **Daten-Validierung**: Sicherstellung korrekter Eingabedaten (z.B. keine leeren Titel oder ungültige Datumsangaben) mittels `jakarta.validation`.
- **In-Memory DB**: Sofort startklar ohne externe Datenbank-Installation.
- **Automatisierte Dokumentation**: Interaktive API-Oberfläche via Swagger UI.

## API-Dokumentation
Sobald die Anwendung läuft, ist die Dokumentation unter folgendem Link erreichbar:
`http://localhost:8080/swagger-ui/index.html`



