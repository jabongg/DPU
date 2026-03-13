package com.example.dpu.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EnrichedGpsPacket {

    private String deviceId;

    private Long vehicleId;
    private String vehicleNumber;

    private Long ownerId;
    private String vehicleOwner;

    private long timestamp;

    private double latitude;
    private double longitude;

    private double speed;
    private double heading;

    private boolean ignition;
}