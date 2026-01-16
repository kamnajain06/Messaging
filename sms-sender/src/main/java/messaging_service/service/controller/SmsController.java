package messaging_service.service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import messaging_service.service.model.SmsSendRequest;
import messaging_service.service.service.SmsService;

@RestController
@RequestMapping("/v1/sms")
@RequiredArgsConstructor
public class SmsController {

    private final SmsService smsService;

    @PostMapping("/send")
    public ResponseEntity<String> sendSms(
            @Valid @RequestBody SmsSendRequest request) {

        String result = smsService.sendSms(request);
        return ResponseEntity.ok(result);
    }
}
