package com.practicas.app.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientJpa extends JpaRepository<ClientEntity,Long> {
    boolean existsByEmail(String email);
}
