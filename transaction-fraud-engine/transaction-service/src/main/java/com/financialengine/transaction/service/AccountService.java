package com.financialengine.transaction.service;

import com.financialengine.transaction.entity.Account;
import com.financialengine.transaction.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account createAccount(String accountNumber, String ownerName) {

        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number is required");
        }

        if (ownerName == null || ownerName.isBlank()) {
            throw new IllegalArgumentException("Owner name is required");
        }

        Account account = new Account();

        account.setAccountNumber(accountNumber);
        account.setOwnerName(ownerName);
        account.setBalance(BigDecimal.ZERO);
        account.setCreatedAt(Instant.now());

        return accountRepository.save(account);
    }

    public Account getAccount(UUID accountId) {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Account not found: " + accountId
                ));
    }
}
