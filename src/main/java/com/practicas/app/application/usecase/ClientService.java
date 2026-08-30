package com.practicas.app.application.usecase;

import com.practicas.app.application.validator.ClientValidator;
import com.practicas.app.domain.model.Client;
import com.practicas.app.domain.port.in.ClientUseCase;
import com.practicas.app.domain.port.out.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClientService implements ClientUseCase {

    private final ClientRepository clientRepository;
    private final ClientValidator clientValidator;

    @Override
    public void registerClient(Client client) {
        clientValidator.validate(client);
        clientRepository.saveClient(client);
    }
}


