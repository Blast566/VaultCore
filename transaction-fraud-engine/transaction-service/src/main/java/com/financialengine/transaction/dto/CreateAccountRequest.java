package com.financialengine.transaction.dto;

public record CreateAccountRequest(
        String accountNumber,
        String ownerName
) {
}
