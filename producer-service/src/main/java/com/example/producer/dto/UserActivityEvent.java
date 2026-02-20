package com.example.producer.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserActivityEvent {
    @NotNull(message = "user_id is required")
    private Integer user_id;

    @NotEmpty(message = "event_type is required")
    private String event_type;

    @NotNull(message = "timestamp is required")
    private Instant timestamp;

    private Map<String, Object> metadata;
}
