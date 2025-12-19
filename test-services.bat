@echo off
REM =====================================================
REM SCRIPT DE TEST DES SERVICES - TP JENKINS CI/CD
REM =====================================================

echo =====================================================
echo    TEST DES SERVICES MICROSERVICES
echo =====================================================
echo.

echo [1/5] Test Eureka Server (port 8761)...
curl -s http://localhost:8761/actuator/health
echo.
echo.

echo [2/5] Test Gateway (port 8888)...
curl -s http://localhost:8888/actuator/health
echo.
echo.

echo [3/5] Test Car Service (port 8081)...
curl -s http://localhost:8081/actuator/health
echo.
echo.

echo [4/5] Test Client Service (port 8082)...
curl -s http://localhost:8082/actuator/health
echo.
echo.

echo [5/5] Test SonarQube (port 9999)...
curl -s http://localhost:9999/api/system/status
echo.
echo.

echo =====================================================
echo    TEST DES APIs REST
echo =====================================================
echo.

echo Liste des voitures (GET /cars):
curl -s http://localhost:8081/cars
echo.
echo.

echo Liste des clients (GET /clients):
curl -s http://localhost:8082/clients
echo.
echo.

echo =====================================================
echo    CONTENEURS DOCKER
echo =====================================================
docker ps --format "table {{.Names}}\t{{.Status}}\t{{.Ports}}"
echo.

pause
