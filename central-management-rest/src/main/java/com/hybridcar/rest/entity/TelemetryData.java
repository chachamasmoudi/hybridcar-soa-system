package com.hybridcar.rest.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "telemetry_data")
@Data
public class TelemetryData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    private LocalDateTime timestamp;

    // Données techniques
    private Double batteryVoltage;
    private Double batteryCurrent;
    private Double stateOfCharge; // %
    private Double batteryTemperature;

    private Integer engineRpm;
    private Double engineTemperature;
    private Double fuelConsumption; // L/100km

    private Double motorPower; // kW
    private Double motorTorque; // Nm
    private Double motorEfficiency; // %

    private Double speed; // km/h
    private String energyMode; // ELECTRIC, HYBRID, GAS

    // Constructeur par défaut
    public TelemetryData() {
        this.timestamp = LocalDateTime.now();
    }

    // Constructeur avec véhicule
    public TelemetryData(Vehicle vehicle) {
        this();
        this.vehicle = vehicle;
    }
}