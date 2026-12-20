
FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY app.java .

RUN javac --add-modules jdk.httpserver app.java

EXPOSE 5000

CMD ["java", "--add-modules", "jdk.httpserver", "App"]
