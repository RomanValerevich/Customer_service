package ru.projects.customer_service.dto.contact;

public record ContactResponse(
        Long id,
        String phone,
        String email
) {
}
