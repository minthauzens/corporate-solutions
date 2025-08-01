.PHONY: run build test debug


run:
	mvn spring-boot:run

build:
	mvn clean install

# Run tests
test:
	mvn test

# lint:
# 	mvn checkstyle:check

debug:
	mvn spring-boot:run -Dspring-boot.run.jvmArguments='-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005'

