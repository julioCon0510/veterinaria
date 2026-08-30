package com.practicas.app.domain.port.out;

import com.practicas.app.domain.model.Client;

public interface ClientRepository {
    void saveClient(Client client);
    boolean existsEmail(String email);
}
