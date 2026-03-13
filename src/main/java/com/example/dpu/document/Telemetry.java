package com.example.dpu.document;

import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "telemetry")
@Data
public class Telemetry {

    @Id
    private String id;

    private String deviceId;

    private Long vehicleId;
    private String vehicleNumber;

    private Long userId;

    private long timestamp;

    private double latitude;
    private double longitude;

    private double speed;
    private double heading;

    private boolean ignition;
}