package com.example.onlinebanking.controller;

import com.example.onlinebanking.model.Account;
import com.example.onlinebanking.model.Transaction;
import com.example.onlinebanking.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<Account> createAccount(@RequestBody Account account) {
        Account saved = service.createAccount(account);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccount(@PathVariable Long id) {
        return ResponseEntity.ok(service.getAccount(id));
    }

    @GetMapping
    public ResponseEntity<List<Account>> allAccounts() {
        return ResponseEntity.ok(service.getAllAccounts());
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestParam Long fromId,
                                           @RequestParam Long toId,
                                           @RequestParam double amount) {
        String res = service.transfer(fromId, toId, amount);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{id}/transactions")
    public ResponseEntity<List<Transaction>> transactions(@PathVariable Long id) {
        List<Transaction> tx = service.getAccountTransactions(id);
        return ResponseEntity.ok(tx);
    }
}
