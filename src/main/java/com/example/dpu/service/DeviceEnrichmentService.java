package com.example.dpu.service;

import com.example.dpu.entity.Device;
import com.example.dpu.entity.User;
import com.example.dpu.entity.Vehicle;
import com.example.dpu.model.EnrichedGpsPacket;
import com.example.dpu.model.RawGpsPacket;
import com.example.dpu.repository.DeviceRepository;
import com.example.dpu.repository.UserRepository;
import com.example.dpu.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeviceEnrichmentService {

    @Autowired
    DeviceRepository deviceRepo;

    @Autowired
    VehicleRepository vehicleRepo;

    @Autowired
    UserRepository userRepo;

    public EnrichedGpsPacket enrich(RawGpsPacket raw) {
        // todo : fetch from sql db postgres
        Device device = deviceRepo
                .findByDeviceId(raw.getDeviceId())
                .orElseThrow();

        Vehicle vehicle =
                vehicleRepo.findById(device.getVehicleId()).orElseThrow();

        User user =
                userRepo.findById(vehicle.getUserId()).orElseThrow();

        // data enrichment for mongodb
        return EnrichedGpsPacket.builder()
                .deviceId(raw.getDeviceId())
                .vehicleId(vehicle.getId())
                .vehicleNumber(vehicle.getVehicleNumber())
                .ownerId(user.getId())
                .vehicleOwner(user.getName())
                .timestamp(raw.getTimestamp())
                .latitude(raw.getLatitude())
                .longitude(raw.getLongitude())
                .speed(raw.getSpeed())
                .heading(raw.getHeading())
                .ignition(raw.isIgnition())
                .build();
    }
}