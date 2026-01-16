package messaging_service.service.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SmsSendRequest {
    @NotBlank
    private String userId;

    @NotBlank
    private String phoneNumber;

    @NotBlank
    private String message;
}
