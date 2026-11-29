FROM maven:4.0.0-rc-4-eclipse-temurin-21 as builder

WORKDIR /app

COPY pom.xml .

COPY src   ./src

RUN mvn clean

RUN mvn package -DskipTests

FROM eclipse-temurin:latest

WORKDIR /app

COPY --from=builder /app/target/SpringJpa.jar .

ENTRYPOINT ["java", "-jar","SpringJpa.jar"]