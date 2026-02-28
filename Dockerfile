# BUILD STAGE
FROM maven:3.9.9-eclipse-temurin-21-alpine AS BUILD
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests

# RUNNING STAGE
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=BUILD /app/target/*.jar app.jar
EXPOSE 8091
ENTRYPOINT [ "java", "-jar", "app.jar" ]