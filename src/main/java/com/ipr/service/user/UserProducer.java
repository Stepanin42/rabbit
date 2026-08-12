package com.ipr.service.user;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ipr.dto.UserRequest;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

@ApplicationScoped
@RequiredArgsConstructor
@Slf4j
public class UserProducer {

    private final ObjectMapper objectMapper;

    @Channel("user-out")
    Emitter<String> emitter;

    public void sendUser(UserRequest request) throws JsonProcessingException {

        emitter.send(objectMapper.writeValueAsString(request));
        log.info("Пользователь {} отправлен в очередь", request);
    }
}
