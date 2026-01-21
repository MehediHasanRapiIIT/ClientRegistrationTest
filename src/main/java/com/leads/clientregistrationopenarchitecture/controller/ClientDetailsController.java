package com.leads.clientregistrationopenarchitecture.controller;

import com.leads.clientregistrationopenarchitecture.dto.request.ClientDetailsRequest;
import com.leads.clientregistrationopenarchitecture.dto.response.ClientDetailsResponse;
import com.leads.clientregistrationopenarchitecture.service.ClientDetailsService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/client-details")
public class ClientDetailsController {

    private final ClientDetailsService clientDetailsService;

    public ClientDetailsController(ClientDetailsService clientDetailsService) {
        this.clientDetailsService = clientDetailsService;
    }

    @PostMapping
    public ResponseEntity<ClientDetailsResponse> saveClientDetails(
            @Valid @RequestBody ClientDetailsRequest request,
            @RequestHeader(value = "record-user-id", defaultValue = "SYSTEM") String recordUserId
    ) {
        ClientDetailsResponse response =
                clientDetailsService.saveClientDetails(request, recordUserId);

        return ResponseEntity.ok(response);
    }
}
