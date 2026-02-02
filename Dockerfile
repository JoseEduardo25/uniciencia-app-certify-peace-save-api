FROM openjdk:17-jdk-slim

#RUN apk --update add tzdata
#RUN echo "America/Bogota" > /etc/timezone
#RUN ln -snf /usr/share/zoneinfo/America/Bogota /etc/localtime && echo America/Bogota > /etc/timezone
ARG DEPENDENCY=target
COPY ${DEPENDENCY}/uniciencia-app-certify-peace-save-api.jar /home/uniciencia-app-certify-peace-save-api.jar

ENV APP_VERSION=APP_VERSION;
ENV DB_SQL_DATABASE=DB_SQL_DATABASE;
ENV DB_SQL_HOST=DB_SQL_HOST;
ENV DB_SQL_PASSWORD=DB_SQL_PASSWORD;
ENV DB_SQL_USERNAME=DB_SQL_USERNAME;
ENV LOG_SERVICE_URL=LOG_SERVICE_URL;
ENV PORT=PORT;

ENTRYPOINT ["java","-jar","-Dspring.profiles.active=release","/home/uniciencia-app-certify-peace-save-api.jar"]