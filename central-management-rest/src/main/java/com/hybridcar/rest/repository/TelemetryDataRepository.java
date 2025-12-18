package com.hybridcar.rest.repository;

import com.hybridcar.rest.entity.TelemetryData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TelemetryDataRepository extends JpaRepository<TelemetryData, Long> {

    // Trouver toutes les données d'un véhicule, triées par date décroissante
    List<TelemetryData> findByVehicleIdOrderByTimestampDesc(Long vehicleId);

    // Trouver la dernière donnée d'un véhicule
    TelemetryData findFirstByVehicleIdOrderByTimestampDesc(Long vehicleId);
}