package com.practicas.app.infrastructure.adapter.in.rest.controller;


import com.practicas.app.domain.port.in.ClientUseCase;
import com.practicas.app.infrastructure.adapter.in.rest.dto.request.ClientRequest;
import com.practicas.app.infrastructure.adapter.in.rest.mapper.ClientRestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("client")
@RequiredArgsConstructor
public class ClientController {

    private final ClientUseCase clientUseCase;
    private final ClientRestMapper clientRestMapper;

    @PostMapping("register")
    public ResponseEntity<Void> createClient(@Valid  @RequestBody ClientRequest clientRequest) {
        clientUseCase.registerClient(clientRestMapper.toDomain(clientRequest));
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
