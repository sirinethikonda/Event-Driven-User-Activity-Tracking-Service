package com.example.consumer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserActivityEvent {
    private Integer user_id;
    private String event_type;
    private Instant timestamp;
    private Map<String, Object> metadata;
}
