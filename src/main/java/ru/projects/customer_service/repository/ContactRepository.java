package ru.projects.customer_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ru.projects.customer_service.entity.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {
    boolean existsByEmail(String email);
}
