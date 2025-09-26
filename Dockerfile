FROM openjdk:17
VOLUME /tmp
EXPOSE 8080
ARG JAR_FILE=target/spring-mtls-simple-0.0.1-SNAPSHOT.jar
ADD ${JAR_FILE} spring-mtls-simple.jar
ENTRYPOINT ["java","-jar","/spring-mtls-simple.jar"]


