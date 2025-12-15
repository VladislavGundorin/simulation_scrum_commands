FROM maven:3.9.6-eclipse-temurin-21 AS builder
WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn -DskipTests package

FROM eclipse-temurin:21-jre
WORKDIR /app
EXPOSE 8080

COPY --from=builder /app/target/*.jar app.jar

CMD ["java","-jar","app.jar"]
