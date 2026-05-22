FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /workspace
COPY pom.xml .
COPY src ./src
RUN mvn -q -DskipTests package

FROM eclipse-temurin:17-jre
WORKDIR /usr/app
COPY --from=build /workspace/target/spring-boot-mysql.jar ./spring-boot-mysql.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","spring-boot-mysql.jar"]
