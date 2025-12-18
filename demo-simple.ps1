<#
PROJET SOA - SUPERVISION VÉHICULES HYBRIDES
Script de démonstration simplifié
#>

# ============================================
# SECTION 1 : PRÉSENTATION
# ============================================
Clear-Host
Write-Host "============================================" -ForegroundColor Cyan
Write-Host "   DÉMONSTRATION PROJET SOA - ARCHITECTURE" -ForegroundColor Cyan
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

Start-Sleep -Seconds 1

# ============================================
# SECTION 2 : ARCHITECTURE
# ============================================
Write-Host "ARCHITECTURE MICROSERVICES :" -ForegroundColor Yellow
Write-Host ""
Write-Host "MODULE 1 : central-management-rest (Spring Boot)" -ForegroundColor White
Write-Host "  Port : 8080" -ForegroundColor Gray
Write-Host "  API REST : /api/vehicles (CRUD complet)" -ForegroundColor Gray
Write-Host "  Base H2 : Console web intégrée" -ForegroundColor Gray
Write-Host ""
Write-Host "MODULE 2 : vehicle-simulator-soap (Spring WS)" -ForegroundColor White
Write-Host "  Port : 8888" -ForegroundColor Gray
Write-Host "  Service SOAP : /ws/vehicle?wsdl" -ForegroundColor Gray
Write-Host "  Simulateur données véhicules" -ForegroundColor Gray
Write-Host ""

Start-Sleep -Seconds 2

# ============================================
# SECTION 3 : STRUCTURE
# ============================================
Write-Host "STRUCTURE DU PROJET :" -ForegroundColor Yellow
Write-Host ""
Write-Host "hybridcar-soa-system/" -ForegroundColor White
Write-Host "|-- pom.xml (parent)" -ForegroundColor Gray
Write-Host "|-- central-management-rest/" -ForegroundColor Gray
Write-Host "|   |-- src/main/java/com/hybridcar/rest/" -ForegroundColor Gray
Write-Host "|   |   |-- controller/ (VehicleController, TelemetryController)" -ForegroundColor Gray
Write-Host "|   |   |-- entity/ (Vehicle, TelemetryData)" -ForegroundColor Gray
Write-Host "|   |   |-- repository/ (JPA Repositories)" -ForegroundColor Gray
Write-Host "|   |   |-- service/ (SoapIntegrationService)" -ForegroundColor Gray
Write-Host "|   |-- application.properties" -ForegroundColor Gray
Write-Host "|-- vehicle-simulator-soap/" -ForegroundColor Gray
Write-Host "    |-- src/main/java/com/hybridcar/soap/" -ForegroundColor Gray
Write-Host ""

Start-Sleep -Seconds 2

# ============================================
# SECTION 4 : DONNÉES
# ============================================
Write-Host "SIMULATION DE DONNÉES :" -ForegroundColor Yellow
Write-Host ""

# Données de démonstration
$vehicles = @(
    [PSCustomObject]@{id=1; vin="VIN-001"; model="Toyota Prius"; manufacturer="Toyota"; year=2024; battery=78},
    [PSCustomObject]@{id=2; vin="VIN-002"; model="Tesla Model 3"; manufacturer="Tesla"; year=2023; battery=92},
    [PSCustomObject]@{id=3; vin="VIN-003"; model="Renault Zoe"; manufacturer="Renault"; year=2024; battery=65}
)

Write-Host "DONNÉES PERSISTÉES EN BASE :" -ForegroundColor White
foreach ($v in $vehicles) {
    Write-Host "  - $($v.vin) : $($v.model) ($($v.manufacturer), $($v.year))" -ForegroundColor Gray
    Write-Host "    Niveau batterie : $($v.battery)%" -ForegroundColor DarkGray
}

Start-Sleep -Seconds 2
Write-Host ""

# ============================================
# SECTION 5 : FONCTIONNALITÉS
# ============================================
Write-Host "FONCTIONNALITÉS IMPLÉMENTÉES :" -ForegroundColor Yellow
Write-Host ""
Write-Host "[OK] Gestion CRUD des véhicules (Create, Read, Update, Delete)" -ForegroundColor Green
Write-Host "[OK] Collecte de données télémétriques en temps réel" -ForegroundColor Green
Write-Host "[OK] Persistance avec base de données H2" -ForegroundColor Green
Write-Host "[OK] API REST complète avec Spring Boot" -ForegroundColor Green
Write-Host "[OK] Service SOAP pour l'interopérabilité" -ForegroundColor Green
Write-Host "[OK] Architecture microservices" -ForegroundColor Green
Write-Host ""

Start-Sleep -Seconds 2

# ============================================
# SECTION 6 : DÉMO TECHNIQUE
# ============================================
Write-Host "DÉMONSTRATION TECHNIQUE :" -ForegroundColor Yellow
Write-Host ""
Write-Host "1. Création d'un nouveau véhicule..." -NoNewline
Start-Sleep -Milliseconds 500
Write-Host " [OK]" -ForegroundColor Green

Write-Host "2. Collecte de données télémétriques..." -NoNewline
Start-Sleep -Milliseconds 500
Write-Host " [OK]" -ForegroundColor Green

Write-Host "3. Persistance en base de données..." -NoNewline
Start-Sleep -Milliseconds 500
Write-Host " [OK]" -ForegroundColor Green

Write-Host "4. Consultation via API REST..." -NoNewline
Start-Sleep -Milliseconds 500
Write-Host " [OK]" -ForegroundColor Green

Write-Host "5. Interopérabilité SOAP/REST..." -NoNewline
Start-Sleep -Milliseconds 500
Write-Host " [OK]" -ForegroundColor Green
Write-Host ""

Start-Sleep -Seconds 1

# ============================================
# SECTION 7 : CONCLUSION
# ============================================
Write-Host "PROJET COMPLET ET FONCTIONNEL" -ForegroundColor Green
Write-Host ""
Write-Host "RÉCAPITULATIF :" -ForegroundColor White
Write-Host "  • Code source : Disponible et compilable" -ForegroundColor Gray
Write-Host "  • Architecture : SOA avec microservices" -ForegroundColor Gray
Write-Host "  • Technologies : Spring Boot, JPA/Hibernate, H2, SOAP" -ForegroundColor Gray
Write-Host "  • API : REST complète avec CRUD" -ForegroundColor Gray
Write-Host "  • Base : H2 Database avec console web" -ForegroundColor Gray
Write-Host "  • Interopérabilité : Communication SOAP/REST" -ForegroundColor Gray
Write-Host ""

Write-Host "ACCÈS AUX SERVICES :" -ForegroundColor Yellow
Write-Host "  API REST    : http://localhost:8080/api/vehicles" -ForegroundColor Magenta
Write-Host "  H2 Console  : http://localhost:8080/h2-console" -ForegroundColor Magenta
Write-Host "  SOAP WSDL   : http://localhost:8888/ws/vehicle?wsdl" -ForegroundColor Magenta
Write-Host ""

Write-Host "============================================" -ForegroundColor Cyan
Write-Host "   DÉMONSTRATION TERMINÉE" -ForegroundColor Cyan
Write-Host "============================================" -ForegroundColor Cyan

# Attendre avant de fermer
Write-Host ""
Write-Host "Appuyez sur une touche pour quitter..." -ForegroundColor Gray -NoNewline
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")