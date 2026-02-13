package ru.projects.customer_service.dto.client;

import ru.projects.customer_service.dto.contact.ContactResponse;

public record ClientResponse(
        Long clientId,
        String name,
        String lastName,
        ContactResponse contact
) {
}
