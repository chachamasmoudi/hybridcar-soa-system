package com.hybridcar.soap;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import java.time.LocalDateTime;

@Endpoint
public class VehicleEndpoint {
    private static final String NAMESPACE_URI = "http://hybridcar.soap/vehicle";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetTelemetryRequest")
    @ResponsePayload
    public GetTelemetryResponse getVehicleTelemetry(@RequestPayload GetTelemetryRequest request) {
        GetTelemetryResponse response = new GetTelemetryResponse();
        response.setVehicleId(request.getVehicleId());

        // Données simulées réalistes
        response.setBatteryVoltage(380 + Math.random() * 40); // 380-420V
        response.setBatteryLevel(20 + Math.random() * 80);    // 20-100%
        response.setEngineRpm(800 + (int)(Math.random() * 4000)); // 800-4800 RPM
        response.setSpeed(30 + Math.random() * 120);          // 30-150 km/h
        response.setTimestamp(LocalDateTime.now().toString());

        return response;
    }

    // Classes internes pour les requêtes/réponses
    public static class GetTelemetryRequest {
        private String vehicleId;

        public String getVehicleId() { return vehicleId; }
        public void setVehicleId(String vehicleId) { this.vehicleId = vehicleId; }
    }

    public static class GetTelemetryResponse {
        private String vehicleId;
        private double batteryVoltage;
        private double batteryLevel;
        private int engineRpm;
        private double speed;
        private String timestamp;

        // Getters et Setters
        public String getVehicleId() { return vehicleId; }
        public void setVehicleId(String vehicleId) { this.vehicleId = vehicleId; }

        public double getBatteryVoltage() { return batteryVoltage; }
        public void setBatteryVoltage(double batteryVoltage) { this.batteryVoltage = batteryVoltage; }

        public double getBatteryLevel() { return batteryLevel; }
        public void setBatteryLevel(double batteryLevel) { this.batteryLevel = batteryLevel; }

        public int getEngineRpm() { return engineRpm; }
        public void setEngineRpm(int engineRpm) { this.engineRpm = engineRpm; }

        public double getSpeed() { return speed; }
        public void setSpeed(double speed) { this.speed = speed; }

        public String getTimestamp() { return timestamp; }
        public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    }
}