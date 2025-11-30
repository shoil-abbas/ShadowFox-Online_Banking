# Online Banking (Spring Boot) - Minimal REST API

## Features
- Create account
- Get account details
- Transfer funds
- Basic transaction recording (debit/credit)

## Run
Requirements: Java 17+, Maven

```bash
mvn clean package
mvn spring-boot:run
```

H2 console: http://localhost:8080/h2-console
JDBC URL: `jdbc:h2:mem:testdb`
