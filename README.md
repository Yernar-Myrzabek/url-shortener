# URL Shortener

A REST API built with Spring Boot and PostgreSQL that shortens URLs.

## How it works
- POST `/shorten` — send a long URL, get back a short code
- GET `/{code}` — redirects to the original URL

## Tech Stack
- Java, Spring Boot
- Spring Data JPA
- PostgreSQL

## Run locally
1. Create a PostgreSQL database called `urlshortener`
2. Update `application.properties` with your credentials
3. Run the app — table is created automatically
4. Test with Postman