package com.practicas.app.infrastructure.adapter.out.persistence;

import com.practicas.app.domain.model.Client;
import com.practicas.app.domain.port.out.ClientRepository;
import com.practicas.app.infrastructure.adapter.out.persistence.mapper.ClientPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ClientAdapter implements ClientRepository {

    private final SpringDataClientRepository springDataClientRepository;
    private final ClientPersistenceMapper clientPersistenceMapper;

    @Override
    public void saveClient(Client client) {
        springDataClientRepository.save(clientPersistenceMapper.toEntity(client));
    }

    @Override
    public boolean existsEmail(String email) {
        return springDataClientRepository.existsByEmail(email);
    }
}

