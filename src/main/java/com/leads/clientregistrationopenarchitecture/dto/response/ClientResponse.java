package com.leads.clientregistrationopenarchitecture.dto.response;

import lombok.Data;

@Data
public class ClientResponse {
    private Long clientId;
    private String message;

    public ClientResponse(){
    }

    public ClientResponse(Long clientId) {
        this.clientId = clientId;
        this.message = "Client created successfully with ID";
    }

    public  ClientResponse(Long clientId, String message) {
        this.clientId = clientId;
        this.message = message;
    }
}
