package com.hybridcar.rest.controller;

import com.hybridcar.rest.entity.TelemetryData;
import com.hybridcar.rest.entity.Vehicle;
import com.hybridcar.rest.repository.TelemetryDataRepository;
import com.hybridcar.rest.repository.VehicleRepository;
import com.hybridcar.rest.service.SoapIntegrationService;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/telemetry")
@CrossOrigin(origins = "*")
public class TelemetryController {

    private final TelemetryDataRepository telemetryRepository;
    private final VehicleRepository vehicleRepository;
    private final SoapIntegrationService soapService;

    public TelemetryController(TelemetryDataRepository telemetryRepository,
                               VehicleRepository vehicleRepository,
                               SoapIntegrationService soapService) {
        this.telemetryRepository = telemetryRepository;
        this.vehicleRepository = vehicleRepository;
        this.soapService = soapService;
    }

    // Collecter les données télémétriques pour un véhicule
    @PostMapping("/collect/{vin}")
    public ResponseEntity<TelemetryData> collectTelemetry(@PathVariable String vin) {
        Vehicle vehicle = vehicleRepository.findByVin(vin);
        if (vehicle == null) {
            return ResponseEntity.notFound().build();
        }

        // Récupérer les données depuis le service SOAP
        TelemetryData telemetryData = soapService.fetchTelemetryFromSoap(vin);
        telemetryData.setVehicle(vehicle);

        // Sauvegarder
        TelemetryData saved = telemetryRepository.save(telemetryData);

        // Mettre à jour le véhicule
        vehicle.setLastKnownBatteryLevel(telemetryData.getStateOfCharge());
        vehicle.setLastUpdate(LocalDateTime.now());
        vehicleRepository.save(vehicle);

        return ResponseEntity.ok(saved);
    }

    // Historique des données d'un véhicule
    @GetMapping("/vehicle/{vehicleId}")
    public List<TelemetryData> getVehicleTelemetryHistory(@PathVariable Long vehicleId) {
        return telemetryRepository.findByVehicleIdOrderByTimestampDesc(vehicleId);
    }

    // Dernières données d'un véhicule
    @GetMapping("/vehicle/{vehicleId}/latest")
    public ResponseEntity<TelemetryData> getLatestTelemetry(@PathVariable Long vehicleId) {
        TelemetryData data = telemetryRepository.findFirstByVehicleIdOrderByTimestampDesc(vehicleId);
        if (data != null) {
            return ResponseEntity.ok(data);
        }
        return ResponseEntity.notFound().build();
    }

    // Collecte automatique toutes les minutes
    @Scheduled(fixedRate = 60000) // 60 secondes
    public void autoCollectTelemetry() {
        List<Vehicle> activeVehicles = vehicleRepository.findAll()
                .stream()
                .filter(v -> v.getStatus() == Vehicle.VehicleStatus.ACTIVE)
                .toList();

        for (Vehicle vehicle : activeVehicles) {
            try {
                TelemetryData data = soapService.fetchTelemetryFromSoap(vehicle.getVin());
                data.setVehicle(vehicle);
                telemetryRepository.save(data);

                vehicle.setLastKnownBatteryLevel(data.getStateOfCharge());
                vehicle.setLastUpdate(LocalDateTime.now());
                vehicleRepository.save(vehicle);

                System.out.println(" Données collectées pour: " + vehicle.getVin());
            } catch (Exception e) {
                System.err.println(" Erreur pour " + vehicle.getVin() + ": " + e.getMessage());
            }
        }
    }
}