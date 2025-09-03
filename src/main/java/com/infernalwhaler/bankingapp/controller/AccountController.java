package com.infernalwhaler.bankingapp.controller;

import com.infernalwhaler.bankingapp.dto.AccountDto;
import com.infernalwhaler.bankingapp.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


/**
 * @author Sdeseure
 * @project banking-app
 * @date 2/09/2025
 */
@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private static final String AMOUNT = "amount";
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<AccountDto> createAccount(@RequestBody AccountDto accountDto) {
        return new ResponseEntity<>(accountService.createAccount(accountDto), HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<AccountDto> findAccountById(@PathVariable Long id) {
        return new ResponseEntity<>(accountService.findAccountById(id), HttpStatus.FOUND);
    }

    @PutMapping("/{id}/deposit")
    public ResponseEntity<AccountDto> deposit(@PathVariable Long id, @RequestBody Map<String, Double> request) {
        return new ResponseEntity<>(accountService.deposit(id, request.get(AMOUNT)), HttpStatus.OK);
    }

    @PutMapping("{id}/withdraw")
    public ResponseEntity<AccountDto> withdraw(@PathVariable Long id, @RequestBody Map<String, Double> request) {
        return new ResponseEntity<>(accountService.withdraw(id, request.get(AMOUNT)), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<AccountDto>> findAllAccounts() {
        return new ResponseEntity<>(accountService.findAllAccounts(), HttpStatus.FOUND);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteAccountById(@PathVariable Long id) {
        accountService.deleteAccountById(id);
        return new ResponseEntity<>(String.format("Account deleted successfully with id: %d", id), HttpStatus.ACCEPTED);
    }
}
