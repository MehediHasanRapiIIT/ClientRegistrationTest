package com.leads.clientregistrationopenarchitecture.service;


import com.leads.clientregistrationopenarchitecture.dto.request.AccountRequest;
import com.leads.clientregistrationopenarchitecture.dto.response.ClientDetailsResponse;
import com.leads.clientregistrationopenarchitecture.repository.AccountRepository;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    public ClientDetailsResponse saveAccount(AccountRequest request, String recordUserId) {
        return repository.saveAccount(request, recordUserId);
    }
}

