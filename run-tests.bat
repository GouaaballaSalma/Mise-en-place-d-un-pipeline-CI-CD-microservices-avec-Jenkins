@echo off
REM =====================================================
REM RUN ALL TESTS - Windows Script
REM =====================================================

echo =====================================================
echo    RUNNING ALL TESTS
echo =====================================================
echo.

echo [1/2] Testing Car Service...
cd car
call mvn test
if errorlevel 1 (
    echo WARNING: Car Service tests failed!
)
cd ..

echo.
echo [2/2] Testing Client Service...
cd client
call mvn test
if errorlevel 1 (
    echo WARNING: Client Service tests failed!
)
cd ..

echo.
echo =====================================================
echo    TESTS COMPLETE
echo =====================================================
echo.
pause
