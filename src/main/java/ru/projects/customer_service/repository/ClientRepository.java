package ru.projects.customer_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ru.projects.customer_service.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
