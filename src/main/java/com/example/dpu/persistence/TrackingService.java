package com.example.dpu.persistence;

import com.example.dpu.document.Telemetry;
import com.example.dpu.repository.mongo.TelemetryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TrackingService {

    private final TelemetryRepository telemetryRepository;

    public Telemetry getLatestVehicleLocation(Long vehicleId) {
        return telemetryRepository
                .findTopByVehicleIdOrderByTimestampDesc(vehicleId)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));
    }

    public List<Telemetry> getVehicleHistory(Long vehicleId) {
        return telemetryRepository
                .findTop100ByVehicleIdOrderByTimestampDesc(vehicleId);
    }

}