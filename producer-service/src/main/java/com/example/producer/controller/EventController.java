package com.example.producer.controller;

import com.example.producer.dto.UserActivityEvent;
import com.example.producer.service.EventProducer;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController {

    private final EventProducer eventProducer;

    @PostMapping("/track")
    public ResponseEntity<Void> trackEvent(@Valid @RequestBody UserActivityEvent event) {
        eventProducer.publishEvent(event);
        return ResponseEntity.accepted().build();
    }
}
