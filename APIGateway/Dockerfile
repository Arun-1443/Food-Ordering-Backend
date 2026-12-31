
# Stage 1: Build using Maven
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

COPY APIGateway/pom.xml ./pom.xml
COPY APIGateway/src ./src

RUN mvn clean package -DskipTests

# Stage 2: Run application
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=build /app/target/ApiGateway-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
