package ru.projects.customer_service.service;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import ru.projects.customer_service.dto.client.ClientCreateRequest;
import ru.projects.customer_service.entity.Contact;
import ru.projects.customer_service.exception.NotFoundException;
import ru.projects.customer_service.repository.ClientRepository;
import ru.projects.customer_service.repository.ContactRepository;

@ExtendWith(MockitoExtension.class)
class ClientServiceTest {

    @Mock
    private ClientRepository clientRepository;

    @Mock
    private ContactRepository contactRepository;

    @InjectMocks
    private ClientService clientService;

    @Test
    void create_whenContactNotFound_throwsNotFound() {
        when(contactRepository.findById(10L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> clientService.create(new ClientCreateRequest("A", "B", 10L)))
                .isInstanceOf(NotFoundException.class);
    }

    @Test
    void create_whenContactNull_doesNotThrow() {
        clientService.create(new ClientCreateRequest("A", "B", null));
    }
}
