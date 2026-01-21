package com.leads.clientregistrationopenarchitecture.service;

import com.leads.clientregistrationopenarchitecture.repository.ClientRepository;
import org.springframework.stereotype.Service;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Long createClient(String clientName,String recordUserId) {
        return clientRepository.createClient(clientName,recordUserId).getClientId();
    }
}
