package com.leads.clientregistrationopenarchitecture.service;

import com.leads.clientregistrationopenarchitecture.dto.request.AddressRequest;
import com.leads.clientregistrationopenarchitecture.dto.response.AddressResponse;
import com.leads.clientregistrationopenarchitecture.repository.AddressRepository;
import org.springframework.stereotype.Service;

@Service
public class AddressService {

    private final AddressRepository repository;

    public AddressService(AddressRepository repository) {
        this.repository = repository;
    }

    public AddressResponse saveAddress(AddressRequest request, String recordUserId) {
        return repository.saveAddress(request, recordUserId);
    }
}

