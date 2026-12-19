FROM eclipse-temurin:11-jre

WORKDIR /app

COPY target/book-management.jar myapp.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "myapp.jar"]