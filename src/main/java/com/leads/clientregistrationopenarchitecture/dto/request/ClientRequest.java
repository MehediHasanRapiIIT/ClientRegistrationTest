package com.leads.clientregistrationopenarchitecture.dto.request;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ClientRequest {
    @NotBlank(message = "Client name is required")
    private String clientName;

    @NotBlank(message = "Record user ID is required")
    private String recordUserId;
}
