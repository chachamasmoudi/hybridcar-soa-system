package com.hybridcar.rest.controller;

import com.hybridcar.rest.entity.Vehicle;
import com.hybridcar.rest.repository.VehicleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "*")
public class VehicleController {

    private final VehicleRepository vehicleRepository;

    public VehicleController(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    // CREATE - Créer un véhicule
    @PostMapping
    public ResponseEntity<Vehicle> createVehicle(@Valid @RequestBody Vehicle vehicle) {
        // Vérifier si le VIN existe déjà
        if (vehicleRepository.existsByVin(vehicle.getVin())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        vehicle.setRegistrationDate(LocalDateTime.now());
        vehicle.setLastUpdate(LocalDateTime.now());

        Vehicle saved = vehicleRepository.save(vehicle);
        return ResponseEntity
                .created(URI.create("/api/vehicles/" + saved.getId()))
                .body(saved);
    }

    // READ ALL - Lister tous les véhicules
    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // READ ONE - Obtenir un véhicule par ID
    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> getVehicleById(@PathVariable Long id) {
        return vehicleRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // READ BY VIN - Obtenir un véhicule par VIN
    @GetMapping("/vin/{vin}")
    public ResponseEntity<Vehicle> getVehicleByVin(@PathVariable String vin) {
        Vehicle vehicle = vehicleRepository.findByVin(vin);
        if (vehicle != null) {
            return ResponseEntity.ok(vehicle);
        }
        return ResponseEntity.notFound().build();
    }

    // UPDATE - Mettre à jour un véhicule
    @PutMapping("/{id}")
    public ResponseEntity<Vehicle> updateVehicle(
            @PathVariable Long id,
            @Valid @RequestBody Vehicle vehicleDetails) {
        return vehicleRepository.findById(id)
                .map(vehicle -> {
                    vehicle.setModel(vehicleDetails.getModel());
                    vehicle.setManufacturer(vehicleDetails.getManufacturer());
                    vehicle.setProductionYear(vehicleDetails.getProductionYear());
                    vehicle.setStatus(vehicleDetails.getStatus());
                    vehicle.setLastUpdate(LocalDateTime.now());
                    return ResponseEntity.ok(vehicleRepository.save(vehicle));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE - Supprimer un véhicule
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteVehicle(@PathVariable Long id) {
        return vehicleRepository.findById(id)
                .map(vehicle -> {
                    vehicleRepository.delete(vehicle);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}