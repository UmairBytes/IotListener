package com.iot.sensor;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service
public class ListenerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ListenerService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public String processSensorData(Map<String, Object> request) {

        // ✅ Validate mandatory fields
        if (!request.containsKey("id") || !request.containsKey("timestamp")) {
            throw new RuntimeException("Missing required fields: id or timestamp");
        }

        try {
            // Convert to JSON string
            String message = objectMapper.writeValueAsString(request);

            // Log incoming data
            log.info("Received Data: {}", message);

            // Send to Kafka
            kafkaTemplate.send("sensor-readings", message);

            log.info("Message sent to Kafka");

            return "Data sent successfully";

        } catch (Exception e) {
            throw new RuntimeException("Error processing data", e);
        }
    }
}