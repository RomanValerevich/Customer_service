package ru.projects.customer_service.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import ru.projects.customer_service.dto.contact.ContactCreateRequest;
import ru.projects.customer_service.entity.Contact;
import ru.projects.customer_service.exception.ConflictException;
import ru.projects.customer_service.repository.ContactRepository;

@ExtendWith(MockitoExtension.class)
class ContactServiceTest {

    @Mock
    private ContactRepository contactRepository;

    @InjectMocks
    private ContactService contactService;

    @Test
    void create_whenEmailExists_throwsConflict() {
        when(contactRepository.existsByEmail("a@b.com")).thenReturn(true);

        assertThatThrownBy(() -> contactService.create(new ContactCreateRequest("123", "a@b.com")))
                .isInstanceOf(ConflictException.class);
    }

    @Test
    void create_whenOk_returnsResponse() {
        when(contactRepository.existsByEmail("a@b.com")).thenReturn(false);

        Contact saved = new Contact();
        saved.setId(1L);
        saved.setPhone("123");
        saved.setEmail("a@b.com");

        when(contactRepository.save(any(Contact.class))).thenReturn(saved);

        var resp = contactService.create(new ContactCreateRequest("123", "a@b.com"));

        assertThat(resp.id()).isEqualTo(1L);
        assertThat(resp.email()).isEqualTo("a@b.com");
    }
}
