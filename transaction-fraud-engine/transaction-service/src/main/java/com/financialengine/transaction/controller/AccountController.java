
package com.financialengine.transaction.controller;

import com.financialengine.transaction.dto.AccountResponse;
import com.financialengine.transaction.dto.CreateAccountRequest;
import com.financialengine.transaction.entity.Account;
import com.financialengine.transaction.service.AccountService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse createAccount(@Valid @RequestBody CreateAccountRequest request){

        Account account = accountService.createAccount(
                request.accountNumber(),
                request.ownerName()
        );

        return toAccountResponse(account);
    }

    @GetMapping("/{id}")
    public AccountResponse getAccount(@PathVariable("id") UUID id) {

        Account account = accountService.getAccount(id);

        return toAccountResponse(account);
    }

    private AccountResponse toAccountResponse(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getOwnerName(),
                account.getBalance(),
                account.getCreatedAt()
        );
    }
}
