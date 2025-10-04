# Use OpenJDK 17 base image
FROM openjdk:17-jdk-slim

# Set working directory
WORKDIR /app

# Copy the Maven-built WAR file into the container
# This file path assumes the project artifact is named: gestion-station-skii-0.0.1-SNAPSHOT.war
COPY target/gestion-station-skii-0.0.1-SNAPSHOT.war app.war

# Expose the port your Spring Boot app runs on (matching application.properties 8081)
EXPOSE 8081

# Run the Spring Boot app using the java -jar command
ENTRYPOINT ["java","-jar","app.war"]
