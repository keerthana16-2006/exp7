
FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY App.java .

RUN javac --add-modules jdk.httpserver App.java

EXPOSE 5000

CMD ["java", "--add-modules", "jdk.httpserver", "App"]
