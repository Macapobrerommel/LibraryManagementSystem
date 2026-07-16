FROM eclipse-temurin:23-jre

WORKDIR /app

COPY out/production/untitled16/ .

CMD ["java","--enable-preview", "Main"]