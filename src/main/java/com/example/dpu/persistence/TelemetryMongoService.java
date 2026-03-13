package com.example.dpu.persistence;

import com.example.dpu.document.Telemetry;
import com.example.dpu.model.EnrichedGpsPacket;
import com.example.dpu.repository.mongo.TelemetryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class TelemetryMongoService {

    @Autowired
    TelemetryRepository telemetryRepo;


    public void save(EnrichedGpsPacket packet) {

       // MongoClient mongoClient  = new MongoClientImpl();

        Telemetry telemetry = new Telemetry();

        telemetry.setDeviceId(packet.getDeviceId());
        telemetry.setUserId(packet.getOwnerId());
        telemetry.setVehicleId(packet.getVehicleId());
        telemetry.setLatitude(packet.getLatitude());
        telemetry.setLongitude(packet.getLongitude());
        telemetry.setSpeed(packet.getSpeed());
        telemetry.setHeading(packet.getHeading());
        telemetry.setIgnition(packet.isIgnition());
        telemetry.setTimestamp(Instant.now().toEpochMilli());

        telemetryRepo.save(telemetry);

        // MongoDB save will be implemented later
        System.out.println("Saving to Mongo: " + packet);
    }

}