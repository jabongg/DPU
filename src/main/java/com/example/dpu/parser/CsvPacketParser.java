package com.example.dpu.parser;

import com.example.dpu.model.RawGpsPacket;
import org.springframework.stereotype.Component;

@Component
public class CsvPacketParser {

    public RawGpsPacket parse(String payload) {

        String[] parts = payload.split(",");

        return new RawGpsPacket(
                parts[0],
                Long.parseLong(parts[1]),
                Double.parseDouble(parts[2]),
                Double.parseDouble(parts[3]),
                Double.parseDouble(parts[4]),
                Double.parseDouble(parts[5]),
                "ON".equalsIgnoreCase(parts[6])
        );
    }
}