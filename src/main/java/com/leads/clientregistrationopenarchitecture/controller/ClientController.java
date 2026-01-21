package com.leads.clientregistrationopenarchitecture.controller;

import com.leads.clientregistrationopenarchitecture.dto.request.ClientRequest;
import com.leads.clientregistrationopenarchitecture.dto.response.ClientResponse;
import com.leads.clientregistrationopenarchitecture.service.ClientService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping
    public ResponseEntity<ClientResponse> createClient(@Valid @RequestBody ClientRequest request) {
        Long ClientId = clientService.createClient(request.getClientName(), request.getRecordUserId());
        return ResponseEntity.ok(new ClientResponse(ClientId));
    }
}
