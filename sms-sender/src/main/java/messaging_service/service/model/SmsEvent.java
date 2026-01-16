package messaging_service.service.model;

import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SmsEvent {
    private String userId;
    private String phoneNumber;
    private String message;
    private String status; // SUCCESS, FAIL, BLOCKED

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Instant timestamp;
}
