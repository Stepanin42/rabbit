package com.ipr.service.order;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ipr.dto.OrderRequest;
import com.ipr.entity.Order;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.reactive.messaging.Incoming;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@ApplicationScoped
@Slf4j
public class OrderConsumer {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Incoming("orders-in")
    public void process(byte[] payload) throws IOException {
        String json = new String(payload, StandardCharsets.UTF_8);
        log.info("Получен заказ {}", json);
        OrderRequest request = objectMapper.readValue(payload, OrderRequest.class);
        Order order = new Order(request.getProduct(), request.getCount(), request.getPrice());
        log.info("Заказ сохранен {}", order.getUuid());
        //Бизнес логика с обработкой заказа
    }
}
