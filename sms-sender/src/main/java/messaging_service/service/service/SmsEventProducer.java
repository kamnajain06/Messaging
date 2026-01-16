package messaging_service.service.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import messaging_service.service.model.SmsEvent;

@Service
@RequiredArgsConstructor
public class SmsEventProducer {
    private final KafkaTemplate<String, SmsEvent> kafkaTemplate;
    private static final String TOPIC = "sms-events";

    public void sendEvent(SmsEvent event) {
        kafkaTemplate.send(TOPIC, event.getUserId(), event);
    }
}
