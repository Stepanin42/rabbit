package com.ipr.service.user;

import jakarta.enterprise.context.ApplicationScoped;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
@Slf4j
public class UserFinalDlqConsumer {

    @Incoming("user-final-dlq-in")
    public void process(String json) {
        log.error("!!! ЗАКАЗ В ФИНАЛЬНОМ DLQ, ТРЕБУЕТ РУЧНОГО РАЗБОРА: " + json);
    }
}
