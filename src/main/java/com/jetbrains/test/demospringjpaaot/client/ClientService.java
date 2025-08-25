package com.jetbrains.test.demospringjpaaot.client;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
class ClientService {

    private final ClientRepository clientRepository;

    ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public @Nullable List<Client> findAll() {
        return clientRepository.findAll();
    }

    public @Nullable Client findByEmail(String email) {
        return clientRepository.findByEmail(email).orElse(null);
    }
}
