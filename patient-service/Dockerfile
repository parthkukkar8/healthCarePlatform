# ======================
# Stage 1: Build the jar
# ======================
FROM maven:3.9.9-eclipse-temurin-17 AS builder

WORKDIR /app

# Copy pom.xml and download dependencies
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source and build
COPY src ./src
RUN mvn clean package -DskipTests

# ======================
# Stage 2: Run the app
# ======================
FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

# Copy jar from builder
COPY --from=builder /app/target/patient-service-0.0.1-SNAPSHOT.jar app.jar

# Expose app port
EXPOSE 4000

# Run the app
ENTRYPOINT ["java", "-jar", "app.jar"]
