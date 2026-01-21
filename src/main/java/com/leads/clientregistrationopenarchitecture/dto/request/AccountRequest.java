package com.leads.clientregistrationopenarchitecture.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AccountRequest {

    @NotNull(message = "Office ID is required")
    private Long officeId;
    @NotNull(message = "Client account serial no is required")
    private Long clientAccountSerialNo;

    private String accountNumber;
    @NotNull(message = "Client ID is required")
    private Long clientId;
    @NotBlank(message = "Account Title is required")
    private String accountTitle;
    @NotNull(message=" Account opening date is required")
    private LocalDate accountOpeningDate;
    @NotNull(message=" Account Effective date is required")
    private LocalDate accountEffectiveDate;
    @NotNull(message=" Account expiry date is required")
    private LocalDate accountExpiryDate;
    @NotNull(message=" Limit amount is required")
    @Positive(message = "Limit amount must be positive")
    private BigDecimal limitAmount;
    @Size(max = 1, message = "Remarks cannot exceed 1 characters")
    private String entityId;


}
