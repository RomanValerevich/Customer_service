package ru.projects.customer_service.dto.client;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ClientCreateRequest(
        @NotBlank @Size(max = 128) String name,
        @NotBlank @Size(max = 128) String lastName,
        Long contactId
) {
}
