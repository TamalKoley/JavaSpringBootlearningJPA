FROM eclipse-temurin:latest
WORKDIR /app
COPY target/SpringJpa.jar .
ENTRYPOINT ["java", "-jar","SpringJpa.jar"]