@echo off
echo ====================================
echo   CONSTRUCTION PROJET SOA
echo ====================================
echo.

echo [1/3] Construction module SOAP...
cd vehicle-simulator-soap
call mvn clean package -DskipTests
if %ERRORLEVEL% NEQ 0 goto :error
cd ..

echo [2/3] Construction module REST...
cd central-management-rest
call mvn clean package -DskipTests
if %ERRORLEVEL% NEQ 0 goto :error
cd ..

echo [3/3] Construction terminee!
echo JARs disponibles dans les dossiers target/
echo.
echo Pour demarrer: demo.bat
echo.
goto :end

:error
echo.
echo ERREUR lors de la construction!
pause
exit /b 1

:end
pause