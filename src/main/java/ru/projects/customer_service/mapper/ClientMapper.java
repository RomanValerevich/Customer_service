package ru.projects.customer_service.mapper;

import ru.projects.customer_service.dto.client.ClientResponse;
import ru.projects.customer_service.entity.Client;

public final class ClientMapper {

    private ClientMapper() {
    }

    public static ClientResponse toResponse(Client client) {
        if (client == null) {
            return null;
        }
        return new ClientResponse(
                client.getClientId(),
                client.getName(),
                client.getLastName(),
                ContactMapper.toResponse(client.getContact())
        );
    }
}
