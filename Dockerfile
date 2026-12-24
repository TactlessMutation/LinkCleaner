# Use lightweight JDK image
FROM eclipse-temurin:17-jdk-alpine

# Set working directory
WORKDIR /app

# Copy built jar
COPY target/linkcleaner-1.0.jar app.jar

# Run application
ENTRYPOINT ["java", "-jar", "app.jar"]
