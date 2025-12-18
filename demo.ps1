Write-Host "=== DÉMONSTRATION PROJET SOA ===" -ForegroundColor Cyan
Write-Host ""

# Test de connexion
Write-Host "1. Test du service REST..." -ForegroundColor Yellow
try {
    $test = Invoke-RestMethod -Uri "http://localhost:8080/api/vehicles" -Method Get -UseBasicParsing
    Write-Host "   ✅ Service actif" -ForegroundColor Green
} catch {
    Write-Host "   ❌ Service non disponible" -ForegroundColor Red
    exit
}

# Créer un véhicule
Write-Host "`n2. Création d'un véhicule..." -ForegroundColor Yellow
$vin = "DEMO-" + (Get-Random -Minimum 100 -Maximum 999)
$body = @{
    vin = $vin
    model = "Toyota Prius"
    manufacturer = "Toyota"
    productionYear = 2024
} | ConvertTo-Json

try {
    $vehicle = Invoke-RestMethod -Uri "http://localhost:8080/api/vehicles" -Method Post -Body $body -ContentType "application/json" -UseBasicParsing
    Write-Host "   ✅ Véhicule créé : $($vehicle.vin)" -ForegroundColor Green
} catch {
    Write-Host "   ❌ Erreur création" -ForegroundColor Red
}

# Afficher tous les véhicules
Write-Host "`n3. Liste des véhicules :" -ForegroundColor Yellow
$vehicles = Invoke-RestMethod -Uri "http://localhost:8080/api/vehicles" -Method Get -UseBasicParsing
$vehicles | Format-Table -Property vin, model, manufacturer, productionYear -AutoSize

Write-Host "`n=== FIN DE DÉMO ===" -ForegroundColor Cyan
Write-Host "API: http://localhost:8080/api/vehicles" -ForegroundColor Magenta