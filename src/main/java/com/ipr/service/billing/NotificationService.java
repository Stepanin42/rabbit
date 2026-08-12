package com.ipr.service.billing;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ipr.dto.BillingRequest;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.reactive.messaging.Incoming;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

//Можно представить что этот класс является частью другого сервиса
@ApplicationScoped
@AllArgsConstructor
@Slf4j
public class NotificationService {

    private final ObjectMapper objectMapper;

    @Incoming("notification-in")
    public void process(byte[] payload) throws IOException {
        String json = new String(payload, StandardCharsets.UTF_8);
        log.info("Получена оплата для отправки уведомления {}", json);
        BillingRequest request = objectMapper.readValue(payload, BillingRequest.class);
        //Бизнес для отправки уведомления
    }
}
