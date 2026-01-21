package com.leads.clientregistrationopenarchitecture.controller;

import org.springframework.web.bind.annotation.RestController;

import com.leads.clientregistrationopenarchitecture.dto.request.AddressRequest;
import com.leads.clientregistrationopenarchitecture.dto.response.AddressResponse;
import com.leads.clientregistrationopenarchitecture.service.AddressService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/client-address")
public class AddressController {

    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @PostMapping
    public ResponseEntity<AddressResponse> saveAddress(
            @Valid @RequestBody AddressRequest request,
            @RequestHeader(value = "record-user-id", defaultValue = "SYSTEM") String recordUserId
    ) {

        AddressResponse response =
                addressService.saveAddress(request, recordUserId);

        return ResponseEntity.ok(response);
    }
}

