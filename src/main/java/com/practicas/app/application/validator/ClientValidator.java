package com.practicas.app.application.validator;

import com.practicas.app.application.constant.ClientErrorMessage;
import com.practicas.app.domain.exceptions.DuplicateResourceException;
import com.practicas.app.domain.model.Client;
import com.practicas.app.domain.port.out.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ClientValidator {

    private final ClientRepository clientRepository;

    public void validate(Client client) {
        if (clientRepository.existsEmail(client.getEmail())) {
            throw new DuplicateResourceException(ClientErrorMessage.EMAIL_ALREADY_EXISTS);
        }
    }
}

