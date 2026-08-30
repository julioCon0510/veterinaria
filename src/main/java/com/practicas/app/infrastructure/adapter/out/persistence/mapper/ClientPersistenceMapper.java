package com.practicas.app.infrastructure.adapter.out.persistence.mapper;

import com.practicas.app.domain.model.Client;
import com.practicas.app.infrastructure.adapter.out.persistence.ClientEntity;
import org.mapstruct.Mapper;

@Mapper
public interface ClientPersistenceMapper {
    ClientEntity toEntity(Client client);
    Client toDomain(ClientEntity entity);
}
