FROM maven:3.9.9-eclipse-temurin-8 AS build
WORKDIR /src
COPY pom.xml .
COPY src ./src
RUN mvn -B clean package
FROM tomcat:9.0-jdk8-temurin
COPY --from=build /src/target/game-growth-system.war /usr/local/tomcat/webapps/game-growth-system.war
EXPOSE 8080
