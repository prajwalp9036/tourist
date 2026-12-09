# Roamly Tourism Website

A simple Spring Boot tourism site with sample tour listings, styled as a responsive landing page.

## Requirements

- Java 17+
- Maven 3.6+

## Run locally

```shell
mvn spring-boot:run
```

Open `http://localhost:8080`.

## Build the WAR

```shell
mvn clean package
```

The deployable WAR is created at `target/tourism-website.war`. It can also be run with `java -jar target/tourism-website.war`.
