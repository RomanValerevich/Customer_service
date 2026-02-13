package ru.projects.customer_service.dto.contact;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ContactUpdateRequest(
        @NotBlank @Size(max = 32) String phone,
        @NotBlank @Email @Size(max = 255) String email
) {
}
