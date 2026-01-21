package com.leads.clientregistrationopenarchitecture.controller;

import com.leads.clientregistrationopenarchitecture.dto.request.AccountRequest;
import com.leads.clientregistrationopenarchitecture.dto.response.ClientDetailsResponse;
import com.leads.clientregistrationopenarchitecture.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/client-account")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<ClientDetailsResponse> saveAccount(
            @Valid @RequestBody AccountRequest request,
            @RequestHeader(value = "record-user-id", defaultValue = "SYSTEM") String recordUserId
    ) {

        ClientDetailsResponse response =
                accountService.saveAccount(request, recordUserId);

        return ResponseEntity.ok(response);
    }
}

