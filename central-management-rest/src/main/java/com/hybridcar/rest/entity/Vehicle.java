package com.hybridcar.rest.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "vehicles")
@Data
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String vin; // Vehicle Identification Number

    private String model;
    private String manufacturer;
    private Integer productionYear;

    private LocalDateTime registrationDate;
    private LocalDateTime lastUpdate;

    @Enumerated(EnumType.STRING)
    private VehicleStatus status;

    private Double lastKnownBatteryLevel;

    // Énumération interne
    public enum VehicleStatus {
        ACTIVE, INACTIVE, MAINTENANCE, DIAGNOSTIC
    }

    @PrePersist
    protected void onCreate() {
        registrationDate = LocalDateTime.now();
        lastUpdate = LocalDateTime.now();
        if (status == null) status = VehicleStatus.ACTIVE;
    }

    @PreUpdate
    protected void onUpdate() {
        lastUpdate = LocalDateTime.now();
    }
}