# Makefile for managing the dev container and Spring Boot app
include .env
export

APP_CONTAINER=app

.PHONY: run build test shell logs lint

# Start Spring Boot
run:
	docker-compose exec $(APP_CONTAINER) mvn spring-boot:run

# Build the application
build:
	docker-compose exec $(APP_CONTAINER) mvn clean package

# Run tests
test:
	docker-compose exec $(APP_CONTAINER) mvn test

# Shell into the container
shell:
	docker-compose exec $(APP_CONTAINER) bash

# View logs
logs:
	docker-compose logs -f $(APP_CONTAINER)

lint:
	docker-compose exec $(APP_CONTAINER) mvn checkstyle:check
