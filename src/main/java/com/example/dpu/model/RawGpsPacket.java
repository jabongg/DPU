package com.example.dpu.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RawGpsPacket {
    private String deviceId;
    private long timestamp;
    private double latitude;
    private double longitude;
    private double speed;
    private double heading;
    private boolean ignition;
}