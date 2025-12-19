@echo off
REM =====================================================
REM BUILD ALL SERVICES - Windows Script
REM =====================================================

echo =====================================================
echo    BUILDING ALL MICROSERVICES
echo =====================================================
echo.

echo [1/4] Building Eureka Server...
cd server_eureka
call mvn clean package -DskipTests -q
if errorlevel 1 (
    echo FAILED: Eureka Server build failed!
    exit /b 1
)
echo OK: Eureka Server built
cd ..

echo [2/4] Building Gateway...
cd gateway
call mvn clean package -DskipTests -q
if errorlevel 1 (
    echo FAILED: Gateway build failed!
    exit /b 1
)
echo OK: Gateway built
cd ..

echo [3/4] Building Car Service...
cd car
call mvn clean package -DskipTests -q
if errorlevel 1 (
    echo FAILED: Car Service build failed!
    exit /b 1
)
echo OK: Car Service built
cd ..

echo [4/4] Building Client Service...
cd client
call mvn clean package -DskipTests -q
if errorlevel 1 (
    echo FAILED: Client Service build failed!
    exit /b 1
)
echo OK: Client Service built
cd ..

echo.
echo =====================================================
echo    ALL SERVICES BUILT SUCCESSFULLY!
echo =====================================================
echo.
echo Next steps:
echo   - Run tests: run-tests.bat
echo   - Start Docker: docker compose -f deploy/docker-compose.yml up -d --build
echo.
pause
