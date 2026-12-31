
# ==========================================
# Stage 1: Build AIService using Maven
# ==========================================
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

# Copy Maven configuration
COPY AIService/pom.xml ./pom.xml

# Copy Java source code
COPY AIService/src ./src

# Build executable JAR
RUN mvn clean package -DskipTests

# ==========================================
# Stage 2: Run AIService
# ==========================================
FROM eclipse-temurin:17-jre

WORKDIR /app

# Copy generated JAR from build stage
COPY --from=build /app/target/AIService-0.0.1-SNAPSHOT.jar app.jar

# Render port
EXPOSE 8086

# Start Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]
