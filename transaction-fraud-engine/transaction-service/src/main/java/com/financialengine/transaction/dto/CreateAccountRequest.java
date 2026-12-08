package com.financialengine.transaction.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateAccountRequest(

        @NotBlank(message = "Account number is required")
        @Size(max = 20, message = "Account number cannot exceed 20 characters")
        String accountNumber,

        @NotBlank(message = "Owner name is required")
        @Size(max = 100, message = "Owner name cannot exceed 100 characters")
        String ownerName

) {
}
