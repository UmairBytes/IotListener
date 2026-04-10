package com.iot.sensor;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/sensor")
public class ListenerController {

    private final ListenerService listenerService;

    public ListenerController(ListenerService listenerService) {
        this.listenerService = listenerService;
    }

    @PostMapping
    public String receiveSensorData(@RequestBody Map<String, Object> request) {
        return listenerService.processSensorData(request);
    }
}