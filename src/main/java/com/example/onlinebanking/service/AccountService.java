package com.example.onlinebanking.service;

import com.example.onlinebanking.model.Account;
import com.example.onlinebanking.model.Transaction;
import com.example.onlinebanking.repo.AccountRepository;
import com.example.onlinebanking.repo.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepo;
    private final TransactionRepository txRepo;

    public AccountService(AccountRepository accountRepo, TransactionRepository txRepo) {
        this.accountRepo = accountRepo;
        this.txRepo = txRepo;
    }

    public Account createAccount(Account account) {
        account.setBalance(0.0);
        return accountRepo.save(account);
    }

    public Account getAccount(Long id) {
        return accountRepo.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
    }

    public List<Account> getAllAccounts() {
        return accountRepo.findAll();
    }

    @Transactional
    public String transfer(Long fromId, Long toId, double amount) {
        if (amount <= 0) {
            return "Amount must be positive";
        }

        Account from = accountRepo.findById(fromId).orElseThrow(() -> new RuntimeException("From account not found"));
        Account to = accountRepo.findById(toId).orElseThrow(() -> new RuntimeException("To account not found"));

        if (from.getBalance() < amount) {
            return "Insufficient balance";
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        Transaction debit = new Transaction("DEBIT", amount);
        debit.setAccount(from);
        txRepo.save(debit);

        Transaction credit = new Transaction("CREDIT", amount);
        credit.setAccount(to);
        txRepo.save(credit);

        accountRepo.save(from);
        accountRepo.save(to);

        return "Transfer successful";
    }

    public List<Transaction> getAccountTransactions(Long accountId) {
        Account acc = getAccount(accountId);
        return acc.getTransactions();
    }
}
