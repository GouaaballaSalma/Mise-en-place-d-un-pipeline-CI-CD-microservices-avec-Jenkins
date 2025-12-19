@echo off
REM =====================================================
REM SCRIPT DE DÉMARRAGE RAPIDE - TP JENKINS CI/CD
REM =====================================================

echo =====================================================
echo    TP JENKINS CI/CD - DÉMARRAGE RAPIDE
echo =====================================================
echo.

REM Vérifier Docker
echo [1/4] Vérification de Docker...
docker --version >nul 2>&1
if errorlevel 1 (
    echo ERREUR: Docker n'est pas installé ou non démarré!
    echo Veuillez installer Docker Desktop et le démarrer.
    pause
    exit /b 1
)
echo OK: Docker est disponible
echo.

REM Démarrer SonarQube
echo [2/4] Démarrage de SonarQube...
docker compose -f sonarqube-compose.yml up -d
echo SonarQube sera disponible sur: http://localhost:9999
echo (Identifiants: admin / admin)
echo.

REM Attendre SonarQube
echo [3/4] Attente du démarrage de SonarQube (60 secondes)...
timeout /t 60
echo.

REM Tester SonarQube
echo [4/4] Test de SonarQube...
curl -s http://localhost:9999/api/system/status
echo.
echo.

echo =====================================================
echo    PROCHAINES ÉTAPES MANUELLES
echo =====================================================
echo.
echo 1. Ouvrir http://localhost:9999 et se connecter (admin/admin)
echo 2. Créer les projets 'car' et 'client'
echo 3. Générer les tokens pour chaque projet
echo 4. Configurer Jenkins avec les tokens
echo 5. Lancer ngrok: ngrok http http://localhost:8080
echo 6. Configurer le webhook GitHub
echo 7. Créer le job Pipeline Jenkins
echo.
echo Consultez GUIDE_JENKINS.txt pour les détails.
echo.
pause
