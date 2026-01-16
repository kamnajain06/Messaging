package messaging_service.service.service;

import java.time.Instant;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import messaging_service.service.model.SmsEvent;
import messaging_service.service.model.SmsSendRequest;

@Service
@RequiredArgsConstructor
public class SmsService {

    private final BlockedUserService blockedUserService;
    private final SmsVendorClient smsVendorClient;
    private final SmsEventProducer smsEventProducer;

    public String sendSms(SmsSendRequest request) {

        if (blockedUserService.isBlocked(request.getUserId())) {

            SmsEvent event = SmsEvent.builder()
                    .userId(request.getUserId())
                    .phoneNumber(request.getPhoneNumber())
                    .message(request.getMessage())
                    .status("BLOCKED")
                    .timestamp(Instant.now())
                    .build();

            smsEventProducer.sendEvent(event);
            return "BLOCKED";
        }

        boolean success = smsVendorClient.sendSms(
                request.getPhoneNumber(),
                request.getMessage());

        String status = success ? "SUCCESS" : "FAIL";

        SmsEvent event = SmsEvent.builder()
                .userId(request.getUserId())
                .phoneNumber(request.getPhoneNumber())
                .message(request.getMessage())
                .status(status)
                .timestamp(Instant.now())
                .build();

        smsEventProducer.sendEvent(event);

        return status;
    }
}
