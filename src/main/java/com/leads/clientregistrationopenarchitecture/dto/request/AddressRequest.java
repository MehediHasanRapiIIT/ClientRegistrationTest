package com.leads.clientregistrationopenarchitecture.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AddressRequest {

    @NotBlank(message = "Address is required")
    private String address;

    @NotNull(message = "Address type ID is required")
    private Long addressTypeId;

    @NotNull(message = "Client ID is required")
    private Long clientId;

    @NotNull(message = "Country ID is required")
    private Long countryId;

    @NotNull(message = "Division ID is required")
    private Long divisionId;

    @NotNull(message = "District ID is required")
    private Long districtId;

    @NotNull(message = "Thana ID is required")
    private Long thanaId;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "Zip code is required")
    private String zipCode;

    @NotBlank(message = "Mobile number is required")
    private String mobileNumber;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    private String email;
}
