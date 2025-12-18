@echo off
echo ====================================
echo   DEMONSTRATION PROJET SOA
echo ====================================
echo.

echo [1/4] Arret des services...
taskkill /F /IM javaw.exe 2>nul
taskkill /F /IM java.exe 2>nul
timeout /t 2 /nobreak >nul

echo [2/4] Demarrage SOAP (8888)...
start "SOAP Service" /MIN javaw -jar vehicle-simulator-soap\target\vehicle-simulator-soap.jar
timeout /t 10 /nobreak >nul

echo [3/4] Demarrage REST (8080)...
start "REST Service" /MIN javaw -jar central-management-rest\target\central-management-rest.jar
timeout /t 15 /nobreak >nul

echo [4/4] Test automatique...
timeout /t 5 /nobreak >nul
echo.
echo Test 1: Creation vehicule...
curl -X POST http://localhost:8080/api/vehicles ^
  -H "Content-Type: application/json" ^
  -d "{\"vin\":\"HYB-001\",\"model\":\"Toyota Prius\",\"manufacturer\":\"Toyota\",\"productionYear\":2024}"
echo.
echo.

echo Test 2: Liste vehicules...
curl http://localhost:8080/api/vehicles
echo.
echo.

echo ====================================
echo        SERVICES ACTIFS
echo ====================================
echo.
echo 1. SOAP Service: http://localhost:8888/ws/vehicle
echo    WSDL: http://localhost:8888/ws/vehicle?wsdl
echo.
echo 2. REST API: http://localhost:8080/api/vehicles
echo    H2 Console: http://localhost:8080/h2-console
echo.
echo ====================================
echo Appuyez sur Entree pour arreter...
pause

taskkill /F /IM javaw.exe 2>nul
echo Services arretes.