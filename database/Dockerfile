FROM postgres:15-alpine

ENV POSTGRES_USER=crediya_user
ENV POSTGRES_PASSWORD=crediya_pass
ENV POSTGRES_DB=crediya_auth

COPY ./01_init.sql /docker-entrypoint-initdb.d/

EXPOSE 5432