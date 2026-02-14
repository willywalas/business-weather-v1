FROM eclipse-temurin:21-jdk
EXPOSE 8080
ADD target/business-weather-v1.jar business-weather-v1.jar
ENTRYPOINT ["java","-jar","/business-weather-v1.jar"]