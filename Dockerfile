FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

# Copy pre-downloaded Gradle to avoid SSL issues downloading wrapper inside Docker
COPY .gradle-local/wrapper/dists/gradle-9.5.1-bin/manual/gradle-9.5.1 /opt/gradle
COPY local-maven-repo ./local-maven-repo
ENV PATH="/opt/gradle/bin:${PATH}"

COPY settings.gradle build.gradle ./
COPY gradle ./gradle
COPY src ./src

RUN gradle bootJar --no-daemon

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
