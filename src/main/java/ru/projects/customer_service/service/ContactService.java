package ru.projects.customer_service.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ru.projects.customer_service.dto.contact.ContactCreateRequest;
import ru.projects.customer_service.dto.contact.ContactResponse;
import ru.projects.customer_service.dto.contact.ContactUpdateRequest;
import ru.projects.customer_service.entity.Contact;
import ru.projects.customer_service.exception.ConflictException;
import ru.projects.customer_service.exception.NotFoundException;
import ru.projects.customer_service.mapper.ContactMapper;
import ru.projects.customer_service.repository.ContactRepository;

@Service
public class ContactService {

    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @Transactional(readOnly = true)
    public List<ContactResponse> getAll() {
        return contactRepository.findAll().stream().map(ContactMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public ContactResponse getById(long id) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Contact not found: " + id));
        return ContactMapper.toResponse(contact);
    }

    @Transactional
    public ContactResponse create(ContactCreateRequest request) {
        if (contactRepository.existsByEmail(request.email())) {
            throw new ConflictException("Contact with email already exists: " + request.email());
        }

        Contact contact = new Contact();
        contact.setPhone(request.phone());
        contact.setEmail(request.email());

        try {
            return ContactMapper.toResponse(contactRepository.save(contact));
        } catch (DataIntegrityViolationException e) {
            throw new ConflictException("Contact conflict");
        }
    }

    @Transactional
    public ContactResponse update(long id, ContactUpdateRequest request) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Contact not found: " + id));

        if (!contact.getEmail().equals(request.email()) && contactRepository.existsByEmail(request.email())) {
            throw new ConflictException("Contact with email already exists: " + request.email());
        }

        contact.setPhone(request.phone());
        contact.setEmail(request.email());

        try {
            return ContactMapper.toResponse(contactRepository.save(contact));
        } catch (DataIntegrityViolationException e) {
            throw new ConflictException("Contact conflict");
        }
    }

    @Transactional
    public void delete(long id) {
        if (!contactRepository.existsById(id)) {
            throw new NotFoundException("Contact not found: " + id);
        }
        try {
            contactRepository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new ConflictException("Contact is used by client(s)");
        }
    }
}
