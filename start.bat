@echo off
echo Iniciando PostgreSQL para CrediYa Autenticación...

echo.
echo 1. Iniciando PostgreSQL con Docker...
docker-compose up -d

echo.
echo 2. Esperando que PostgreSQL esté listo...
timeout /t 10

echo.
echo 3. Compilando microservicio...
call gradlew clean build -x test
if %errorlevel% neq 0 (
    echo Error en compilación
    exit /b 1
)

echo.
echo 4. Iniciando microservicio...
echo ✅ PostgreSQL: http://localhost:5432
echo ✅ API: http://localhost:8080/api/v1/usuarios
echo ✅ Swagger: http://localhost:8080/swagger-ui.html
echo.
call gradlew bootRun