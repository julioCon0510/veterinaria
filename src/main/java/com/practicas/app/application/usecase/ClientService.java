package com.practicas.app.application.usecase;

import com.practicas.app.domain.model.Client;
import com.practicas.app.domain.port.in.ClientUseCase;
import com.practicas.app.domain.port.out.ClientRepository;
import com.practicas.app.domain.validationsServices.ClientValidations;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClientService implements ClientUseCase {

    private final ClientRepository clientRepository;
    private final ClientValidations clientValidations;

    @Override
    public void registerClient(Client client) {
        clientValidations.validations(client);
        clientRepository.saveClient(client);
    }
}

