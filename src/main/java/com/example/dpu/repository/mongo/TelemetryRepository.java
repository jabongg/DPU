package com.example.dpu.repository.mongo;

import com.example.dpu.document.Telemetry;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface TelemetryRepository  extends MongoRepository<Telemetry, String> {
    /**
     * finds latest geolocation for live tracking
     * @param vehicleId
     * @return
     */
    Optional<Telemetry> findTopByVehicleIdOrderByTimestampDesc(Long vehicleId);

    /**
     * finds last 100 geolocations to create a path to map on UI
     * @param vehicleId
     * @return
     */
    List<Telemetry> findTop100ByVehicleIdOrderByTimestampDesc(Long vehicleId);

}