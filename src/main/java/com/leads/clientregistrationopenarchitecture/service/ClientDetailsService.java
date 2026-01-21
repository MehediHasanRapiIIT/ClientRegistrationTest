package com.leads.clientregistrationopenarchitecture.service;

import com.leads.clientregistrationopenarchitecture.dto.request.ClientDetailsRequest;
import com.leads.clientregistrationopenarchitecture.dto.response.ClientDetailsResponse;
import com.leads.clientregistrationopenarchitecture.repository.ClientDetailsRepository;
import org.springframework.stereotype.Service;

@Service
public class ClientDetailsService {

    private final ClientDetailsRepository repository;

    public ClientDetailsService(ClientDetailsRepository repository) {
        this.repository = repository;
    }

    public ClientDetailsResponse saveClientDetails(
            ClientDetailsRequest request,
            String recordUserId
    ) {
        return repository.saveClientDetails(request, recordUserId);
    }
}

