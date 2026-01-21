package com.leads.clientregistrationopenarchitecture.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ClientDetailsRequest {
    @NotNull(message = "Client ID is required")
    private String clientId;
    @NotBlank(message = "Father name is required")
    private String fatherName;
    @NotBlank(message = "Mother name is required")
    private String motherName;
    @NotBlank(message = "Gender is required")
    private String gender;
    @NotNull(message = "Date of birth is required")
    private LocalDate dateOfBirth;
    @NotBlank(message = "Marital status is required")
    private String maritalStatus;
    private String spouseName;
    @NotNull(message = "NID number is required")
    private String nidNumber;

}
