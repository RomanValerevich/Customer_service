package ru.projects.customer_service.mapper;

import ru.projects.customer_service.dto.contact.ContactResponse;
import ru.projects.customer_service.entity.Contact;

public final class ContactMapper {

    private ContactMapper() {
    }

    public static ContactResponse toResponse(Contact contact) {
        if (contact == null) {
            return null;
        }
        return new ContactResponse(contact.getId(), contact.getPhone(), contact.getEmail());
    }
}
