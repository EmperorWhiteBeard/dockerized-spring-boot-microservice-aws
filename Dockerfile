FROM eclipse-temurin:21-jre-alpine
VOLUME /tmp
COPY target/docker-example-microservice-0.0.1-SNAPSHOT.jar docker-example-microservice.jar
ENTRYPOINT ["java","-Djava.security.egd=file:/dev/./urandom","-jar","/docker-example-microservice.jar"]
