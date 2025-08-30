@echo off
echo === Portfolio API Backend Setup ===
echo 1. Installing dependencies...
call mvn clean install

echo 2. Starting application in development mode...
echo Database: H2 in-memory
echo Profile: dev
echo Port: 8080
echo.
echo Access URLs:
echo - API Documentation: http://localhost:8080/swagger-ui.html
echo - H2 Console: http://localhost:8080/h2-console
echo - API Base: http://localhost:8080/api
echo.
echo Default Admin User:
echo - Username: admin
echo - Password: admin123
echo.

call mvn spring-boot:run -Dspring-boot.run.profiles=dev
