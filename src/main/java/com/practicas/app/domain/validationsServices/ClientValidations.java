package com.practicas.app.domain.validationsServices;

import com.practicas.app.domain.model.Client;
import com.practicas.app.domain.port.out.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class ClientValidations {

    private final ClientRepository clientRepository;

    public void validations(Client client) {
        if(clientRepository.existsEmail(client.getEmail())){
            throw new IllegalArgumentException("Correo ya se encuentra registrado");
        }
    }
}
