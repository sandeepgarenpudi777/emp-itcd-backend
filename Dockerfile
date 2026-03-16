# Step 1: Use Java 21 base image
FROM eclipse-temurin:21-jdk-alpine

# Step 2: Set working directory
WORKDIR /app

# Step 3: Copy project files
COPY . .

# Step 4: Build the application
RUN ./mvnw clean package -DskipTests

# Step 5: Run the jar file
CMD ["java", "-jar", "target/emp-jpa-0.0.1-SNAPSHOT.jar"]

# Step 6: Expose port
EXPOSE 8080