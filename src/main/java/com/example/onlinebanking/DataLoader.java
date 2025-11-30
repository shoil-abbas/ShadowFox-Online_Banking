package com.example.onlinebanking;

import com.example.onlinebanking.model.Account;
import com.example.onlinebanking.model.Transaction;
import com.example.onlinebanking.repo.AccountRepository;
import com.example.onlinebanking.repo.TransactionRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class DataLoader {

    private final AccountRepository accountRepo;
    private final TransactionRepository txRepo;

    public DataLoader(AccountRepository accountRepo, TransactionRepository txRepo) {
        this.accountRepo = accountRepo;
        this.txRepo = txRepo;
    }

    @PostConstruct
    public void init() {
        Account a1 = new Account("Sohil", "sohil@example.com");
        a1.setBalance(1000.0);
        accountRepo.save(a1);

        Account a2 = new Account("Ram", "ram@example.com");
        a2.setBalance(500.0);
        accountRepo.save(a2);

        Transaction t1 = new Transaction("CREDIT", 1000.0);
        t1.setAccount(a1);
        txRepo.save(t1);

        Transaction t2 = new Transaction("CREDIT", 500.0);
        t2.setAccount(a2);
        txRepo.save(t2);
    }
}
