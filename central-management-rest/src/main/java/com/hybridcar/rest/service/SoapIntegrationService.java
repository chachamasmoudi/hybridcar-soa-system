package com.hybridcar.rest.service;

import com.hybridcar.rest.entity.TelemetryData;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class SoapIntegrationService {

    public TelemetryData fetchTelemetryFromSoap(String vehicleId) {
        // Simuler des données sans appeler un vrai service SOAP
        return createSimulatedTelemetry(vehicleId);
    }

    private TelemetryData createSimulatedTelemetry(String vehicleId) {
        TelemetryData data = new TelemetryData();

        // Données simulées réalistes
        data.setBatteryVoltage(380.0 + Math.random() * 40.0);
        data.setBatteryCurrent(50.0 + Math.random() * 100.0);
        data.setStateOfCharge(20.0 + Math.random() * 80.0);
        data.setBatteryTemperature(25.0 + Math.random() * 20.0);

        data.setEngineRpm(800 + (int)(Math.random() * 4000));
        data.setEngineTemperature(85.0 + Math.random() * 20.0);
        data.setFuelConsumption(5.5 + Math.random() * 3.0);

        data.setMotorPower(50.0 + Math.random() * 100.0);
        data.setMotorTorque(150.0 + Math.random() * 200.0);
        data.setMotorEfficiency(0.88 + Math.random() * 0.12);

        data.setSpeed(30.0 + Math.random() * 120.0);
        data.setEnergyMode(Math.random() > 0.5 ? "ELECTRIC" : "HYBRID");

        return data;
    }
}