package com.ipr.service.billing;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ipr.dto.BillingRequest;
import com.ipr.entity.Billing;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.reactive.messaging.Incoming;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@ApplicationScoped
@Slf4j
@AllArgsConstructor
public class BillingConsumer {

    private final ObjectMapper objectMapper;

    @Incoming("billing-in")
    public void process(byte[] payload) throws IOException {
        String json = new String(payload, StandardCharsets.UTF_8);
        log.info("Получена оплата {}", json);
        BillingRequest request = objectMapper.readValue(payload, BillingRequest.class);
        Billing billing = new Billing(request.getSum(), request.getCurrencyCode(), request.getDate(), request.getComment());
        log.info("Оплата сохранен {}", billing.getUuid());
        //Бизнес логика с обработкой заказа
    }
}
