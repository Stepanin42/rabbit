package com.ipr.service.order;

import com.ipr.dto.OrderRequest;
import io.quarkus.runtime.util.StringUtil;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

import java.math.BigDecimal;

@ApplicationScoped
@Slf4j
public class OrderProducer {

    @Channel("orders-out")
    Emitter<OrderRequest> emitter;

    public void sendOrder(OrderRequest request) {
        validate(request);

        emitter.send(request);
        log.info("Заказ {} отправлен в очередь", request);
    }

    private void validate(OrderRequest request) {
        if (request.getCount() <= 0) {
            throw new IllegalArgumentException("Количество должно быть положительным");
        }

        if (request.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Цена должна быть положительной");
        }

        if (StringUtil.isNullOrEmpty(request.getProduct())) {
            throw new IllegalArgumentException("Отсутствует продукт");
        }
    }
}
