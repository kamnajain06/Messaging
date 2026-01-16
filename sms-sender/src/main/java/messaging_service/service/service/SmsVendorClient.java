package messaging_service.service.service;

import org.springframework.stereotype.Service;

@Service
public class SmsVendorClient {

    public boolean sendSms(String phone, String message) {
        return Math.random() > 0.2;
    }
}