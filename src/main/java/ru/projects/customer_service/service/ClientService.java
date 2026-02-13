package ru.projects.customer_service.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ru.projects.customer_service.dto.client.ClientCreateRequest;
import ru.projects.customer_service.dto.client.ClientResponse;
import ru.projects.customer_service.dto.client.ClientUpdateRequest;
import ru.projects.customer_service.entity.Client;
import ru.projects.customer_service.entity.Contact;
import ru.projects.customer_service.exception.NotFoundException;
import ru.projects.customer_service.mapper.ClientMapper;
import ru.projects.customer_service.repository.ClientRepository;
import ru.projects.customer_service.repository.ContactRepository;

@Service
public class ClientService {

    private final ClientRepository clientRepository;
    private final ContactRepository contactRepository;

    public ClientService(ClientRepository clientRepository, ContactRepository contactRepository) {
        this.clientRepository = clientRepository;
        this.contactRepository = contactRepository;
    }

    @Transactional(readOnly = true)
    public List<ClientResponse> getAll() {
        return clientRepository.findAll().stream().map(ClientMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public ClientResponse getById(long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Client not found: " + id));
        return ClientMapper.toResponse(client);
    }

    @Transactional
    public ClientResponse create(ClientCreateRequest request) {
        Client client = new Client();
        client.setName(request.name());
        client.setLastName(request.lastName());
        client.setContact(resolveContact(request.contactId()));

        return ClientMapper.toResponse(clientRepository.save(client));
    }

    @Transactional
    public ClientResponse update(long id, ClientUpdateRequest request) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Client not found: " + id));

        client.setName(request.name());
        client.setLastName(request.lastName());
        client.setContact(resolveContact(request.contactId()));

        return ClientMapper.toResponse(clientRepository.save(client));
    }

    @Transactional
    public void delete(long id) {
        if (!clientRepository.existsById(id)) {
            throw new NotFoundException("Client not found: " + id);
        }
        clientRepository.deleteById(id);
    }

    private Contact resolveContact(Long contactId) {
        if (contactId == null) {
            return null;
        }
        return contactRepository.findById(contactId)
                .orElseThrow(() -> new NotFoundException("Contact not found: " + contactId));
    }
}
