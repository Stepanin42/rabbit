package com.ipr.dto;

import lombok.Data;
import lombok.NonNull;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Data
public class UserRequest {

    @NonNull
    private String surname;

    @NonNull
    private String name;

    private String middleName;

    @NonNull
    private String address;

    @Schema(description = "Нужна для указания количества попыток обработки сообщения")
    private Long retryCount;
}
