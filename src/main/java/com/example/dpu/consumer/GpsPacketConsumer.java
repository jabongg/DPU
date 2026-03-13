package com.example.dpu.consumer;

import com.example.dpu.model.EnrichedGpsPacket;
import com.example.dpu.model.RawGpsPacket;
import com.example.dpu.parser.CsvPacketParser;
import com.example.dpu.service.DeviceEnrichmentService;
import com.example.dpu.persistence.TelemetryMongoService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GpsPacketConsumer {

    private final CsvPacketParser parser;
    private final DeviceEnrichmentService enrichmentService;
    private final TelemetryMongoService mongoService;

    @KafkaListener(topics = "gps-topic", groupId = "gps-dpu-group")
    public void consume(String payload) {

        RawGpsPacket raw = parser.parse(payload);

        EnrichedGpsPacket enriched = enrichmentService.enrich(raw);

        mongoService.save(enriched); // it'll save in mongodb.
    }
}