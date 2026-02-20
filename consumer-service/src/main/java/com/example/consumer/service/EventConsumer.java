package com.example.consumer.service;

import com.example.consumer.dto.UserActivityEvent;
import com.example.consumer.model.UserActivity;
import com.example.consumer.repository.UserActivityRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EventConsumer {

    private final UserActivityRepository userActivityRepository;

    @RabbitListener(queues = "${spring.rabbitmq.template.default-receive-queue:user_activity_events}")
    public void consumeEvent(UserActivityEvent event) {
        log.info("Received event: {}", event);

        try {
            UserActivity activity = new UserActivity();
            activity.setUserId(event.getUser_id());
            activity.setEventType(event.getEvent_type());
            activity.setTimestamp(event.getTimestamp());
            activity.setMetadata(event.getMetadata());

            userActivityRepository.save(activity);
            log.info("Event saved to database: {}", activity);
        } catch (Exception e) {
            log.error("Error processing event: {}", event, e);
            // In a real system, we might throw AMQPRejectAndDontRequeueException to DLQ
        }
    }
}
