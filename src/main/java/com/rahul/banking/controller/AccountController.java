package com.rahul.banking.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.rahul.banking.model.Account;
import com.rahul.banking.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/create")
    public Account createAccount(@RequestBody Account account) {
        return accountService.createAccount(account);
    }

    @GetMapping
    public List<Account> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    @PostMapping("/{id}/deposit/{amount}")
    public Account deposit(@PathVariable Long id, @PathVariable double amount) {
        return accountService.deposit(id, amount);
    }

    @PostMapping("/{id}/withdraw/{amount}")
    public Account withdraw(@PathVariable Long id, @PathVariable double amount) {
        return accountService.withdraw(id, amount);
    }
}
