package com.myCompany.unified_listener.service;

import com.myCompany.unified_listener.dto.DeviceReadingRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;


@Slf4j
@Service
public class ListenerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ListenerService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public String processSensorData(DeviceReadingRequest request) {
        try {
            // Convert to JSON string
            String message = objectMapper.writeValueAsString(request.toKafkaPayload());

            log.info("Validated sensor data for id={} at tms={}", request.getId(), request.getTms());
            log.debug("Kafka payload: {}", message);

            // Send to Kafka
            kafkaTemplate.send("sensor-readings", message);

            log.info("Message sent to Kafka topic sensor-readings for id={}", request.getId());

            return "Data sent successfully";

        } catch (Exception e) {
            log.error("Failed to process sensor data for id={}", request.getId(), e);
            throw new RuntimeException("Error processing data", e);
        }
    }
}
