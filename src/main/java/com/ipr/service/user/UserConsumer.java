package com.ipr.service.user;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.ipr.dto.UserRequest;
import com.ipr.entity.User;
import io.smallrye.mutiny.Uni;
import io.smallrye.reactive.messaging.rabbitmq.IncomingRabbitMQMetadata;
import io.vertx.core.json.JsonObject;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.eclipse.microprofile.reactive.messaging.Message;

import java.util.List;
import java.util.Map;

@ApplicationScoped
@Slf4j
@RequiredArgsConstructor
public class UserConsumer {

    private static final int MAX_RETRIES = 3;

    @Channel("user-final-dlq-out")
    Emitter<String> finalDlqEmitter;

    @Incoming("user-in")
    public Uni<Void> process(Message<JsonObject> msg) {
        return Uni.createFrom().item(msg.getPayload())
                .onItem().invoke(json -> {
                    UserRequest request = json.mapTo(UserRequest.class);
                    processOrder(request, msg);
                })
                .onItem().transformToUni(v -> Uni.createFrom().completionStage(msg.ack()))
                .onFailure().recoverWithUni(t -> {
                    try {
                        return handleFailure(msg, t);
                    } catch (JsonProcessingException e) {
                        throw new RuntimeException(e);
                    }
                });
    }

    private void processOrder(UserRequest request, Message<JsonObject> msg) {
        log.info("Обработка пользователя: {} {}", request.getSurname(), request.getName());
        int attempts = getRetryCount(msg);
        // Симуляция сбоя
        if (request.getRetryCount() != null && attempts < request.getRetryCount()) {
            throw new RuntimeException("Симуляция временной ошибки обработки попытка: " + attempts);
        }
        User user = new User(request.getSurname(), request.getName(), request.getMiddleName(), request.getAddress());
        log.info("Пользователь успешно обработан: {} {} {}", user.getUuid(), user.getSurname(), user.getName());
    }

    private Uni<Void> handleFailure(Message<JsonObject> msg, Throwable t) throws JsonProcessingException {
        int attempts = getRetryCount(msg);
        log.warn("Ошибка обработки заказа, попытка {}/{}: {}", attempts, MAX_RETRIES, t.getMessage());

        if (attempts >= MAX_RETRIES) {
            log.error("Превышен лимит попыток ({}), переносим сообщение в финальный DLQ", MAX_RETRIES);
            finalDlqEmitter.send(msg.getPayload().encode());
            return Uni.createFrom().completionStage(msg.ack());
        }

        return Uni.createFrom().completionStage(msg.nack(t));
    }

    @SuppressWarnings("unchecked")
    private int getRetryCount(Message<JsonObject> msg) {
        return msg.getMetadata(IncomingRabbitMQMetadata.class)
                .flatMap(m -> m.getHeader("x-death", List.class))
                .map(list -> {
                    if (list.isEmpty()) {
                        return 0;
                    }
                    Map<String, Object> death = (Map<String, Object>) list.getFirst();
                    Object count = death.get("count");
                    return count != null ? ((Number) count).intValue() : 0;
                })
                .orElse(0);
    }
}
