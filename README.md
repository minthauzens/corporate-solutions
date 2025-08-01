# To run the project in VSCODE:
    - Add extension Dev Containers by Microsoft
    - Dev Containers: Open folder ...
    - Open "/Docker" folder through Dev Container extension

# To launch project in Docker
    - Build docker compose containers
    - Use Makefile to launch application
    - You can use Postman to create users, login. the postman collection is of v2.1



create user:

curl --location --request POST 'http://localhost:8080/api/register' \
--data '{
    "username": "{{admin_username}}",
    "password": "{{admin_password}}",
    "role": "ROLE_ADMIN"
}'

login:
curl --location --request POST 'http://localhost:8080/api/login' \
--data '{
    "username": "{{admin_username}}",
    "password": "{{admin_password}}"
}'

test connection:
curl --location --request GET 'http://localhost:8080/api/hello' \
--header 'Authorization: Bearer {{authToken}}' \
