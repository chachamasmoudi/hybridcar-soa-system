@echo off
echo ====================================
echo  CONSTRUCTION ET LANCEMENT PROJET
echo ====================================
echo.

echo [1/4] Construction module REST...
cd central-management-rest
call mvn clean package -DskipTests
if %ERRORLEVEL% NEQ 0 goto :error
cd ..

echo [2/4] Lancement service REST...
start "REST Service" java -jar central-management-rest\target\central-management-rest-1.0.0.jar
timeout /t 10 /nobreak >nul

echo [3/4] Test du service...
curl http://localhost:8080/api/vehicles
echo.
echo.

echo [4/4] Informations...
echo.
echo ✅ Service démarré !
echo 🌐 API : http://localhost:8080/api/vehicles
echo.
goto :end

:error
echo.
echo ❌ Erreur lors de la construction
echo.
pause
exit /b 1

:end
echo Appuyez sur Entrée pour arrêter...
pause >nul
taskkill /F /IM java.exe 2>nul