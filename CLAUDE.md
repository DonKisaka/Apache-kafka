# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Layout

The actual Maven project lives in the `kafka/` subdirectory (not the repo root). All build commands should be run from `kafka/`.

## Commands

```bash
# Start local Kafka broker (required before running the app)
docker-compose up -d           # from kafka/

# Run the application
./mvnw spring-boot:run

# Run all tests
./mvnw test

# Run a single test class
./mvnw test -Dtest=KafkaApplicationTests

# Build JAR
./mvnw clean package

# Build native executable (requires GraalVM 25+)
./mvnw native:compile -Pnative

# Build Docker image
./mvnw spring-boot:build-image -Pnative
```

## Architecture

This is a minimal Spring Boot 4.0.3 demo of Apache Kafka integration. Everything lives in a single class (`KafkaApplication.java`) plus one record:

- **Producer:** An `ApplicationRunner` bean sends a `DogAdoptionRequest` to topic `dog-adoption-requests` on startup via `KafkaTemplate`.
- **Consumer:** A `@KafkaListener` method on the same class receives messages from the same topic (group `mygroup`) and prints them.
- **Message type:** `DogAdoptionRequest` — a Java record with `dogId` (int) and `dogName` (String), serialized/deserialized as JSON via `JacksonJsonSerializer`/`JacksonJsonDeserializer`.

Kafka broker is provided locally via Docker Compose (`apache/kafka-native:4.0.0`) on port 9092. The app connects to it via Spring Boot's autoconfigured `spring.kafka.*` properties in `application.properties`.
