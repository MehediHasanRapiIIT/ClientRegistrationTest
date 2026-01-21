package com.leads.clientregistrationopenarchitecture.dto.response;

import lombok.Data;

@Data
public class ClientDetailsResponse {

    private String status;
    private String message;
    private Long clientId;

    public ClientDetailsResponse(Long clientId) {
        this.clientId = clientId;
        this.status = "SUCCESS";
        this.message = "Client details saved successfully.";
    }

    public ClientDetailsResponse() {}

    public ClientDetailsResponse(Long clientId, String message, String status) {
        this.clientId = clientId;
        this.message = message;
        this.status = status;
    }
}
