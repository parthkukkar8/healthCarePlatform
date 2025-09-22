# Stage 1: Build the app using Maven
FROM maven:3.9.9-eclipse-temurin-21 AS builder

WORKDIR /app

# Copy pom.xml and download dependencies first (to leverage cache)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code and build
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Run the app with JDK
FROM openjdk:21-jdk-slim AS runner

WORKDIR /app

# Copy built jar from builder stage
COPY --from=builder /app/target/auth-service-0.0.1-SNAPSHOT.jar app.jar

# Expose port
EXPOSE 4005

# Run jar
ENTRYPOINT ["java", "-jar", "app.jar"]
