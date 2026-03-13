package com.example.dpu.controller;

import com.example.dpu.document.Telemetry;
import com.example.dpu.persistence.TrackingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/track")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TrackingController {

    private final TrackingService trackingService;

    @GetMapping("/{vehicleId}")
    public Telemetry trackVehicle(@PathVariable Long vehicleId) {
        return trackingService.getLatestVehicleLocation(vehicleId);
    }

    @GetMapping("/history/{vehicleId}")
    public List<Telemetry> vehicleHistory(@PathVariable Long vehicleId) {
        return trackingService.getVehicleHistory(vehicleId);
    }
}