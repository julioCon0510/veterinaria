package com.practicas.app.infrastructure.adapter.in.rest.mapper;

import com.practicas.app.domain.model.Client;
import com.practicas.app.infrastructure.adapter.in.rest.dto.request.ClientRequest;
import org.mapstruct.Mapper;

@Mapper
public interface ClientRestMapper {
    Client toDomain(ClientRequest clientRequest);
}
