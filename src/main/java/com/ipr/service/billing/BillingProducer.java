package com.ipr.service.billing;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ipr.dto.BillingRequest;
import io.quarkus.runtime.util.StringUtil;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

import java.math.BigDecimal;

@ApplicationScoped
@Slf4j
@RequiredArgsConstructor
public class BillingProducer {

    private final ObjectMapper objectMapper;

    @Channel("billing-out")
    Emitter<String> emitter;

    public void sendBilling(BillingRequest request) throws JsonProcessingException {
        validate(request);

        String json = objectMapper.writeValueAsString(request);
        emitter.send(json);
        log.info("Оплата {} отправлена в очередь", request);
    }

    private void validate(BillingRequest request) {
        if (request.getSum().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }

        if (request.getDate() == null) {
            throw new IllegalArgumentException("Отсутствует дата оплаты");
        }

        if (StringUtil.isNullOrEmpty(request.getCurrencyCode())) {
            throw new IllegalArgumentException("Отсутствует код валюты");
        }
    }
}
