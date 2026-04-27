package com.myCompany.unified_listener.controller;

import com.myCompany.unified_listener.dto.DeviceReadingRequest;
import com.myCompany.unified_listener.service.ListenerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import jakarta.validation.Valid;

@Slf4j
@RestController
@RequestMapping("/listener")
public class ListenerController {

    private final ListenerService listenerService;

    public ListenerController(ListenerService listenerService) {
        this.listenerService = listenerService;
    }

    @PostMapping
    public String receiveSensorData(@Valid @RequestBody DeviceReadingRequest request) {
        log.debug("Incoming sensor request for id={} with optionalFields={}",
                request.getId(),
                request.getOptionalFields().keySet());
        return listenerService.processSensorData(request);
    }
}