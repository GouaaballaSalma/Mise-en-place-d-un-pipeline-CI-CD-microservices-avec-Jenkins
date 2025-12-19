@echo off
REM =====================================================
REM SCRIPT D'ARRÊT - TP JENKINS CI/CD
REM =====================================================

echo =====================================================
echo    ARRÊT DES SERVICES
echo =====================================================
echo.

echo [1/2] Arrêt de SonarQube...
docker compose -f sonarqube-compose.yml down
echo.

echo [2/2] Arrêt des microservices...
cd deploy
docker compose down
cd ..
echo.

echo =====================================================
echo    TOUS LES SERVICES SONT ARRÊTÉS
echo =====================================================
echo.
pause
