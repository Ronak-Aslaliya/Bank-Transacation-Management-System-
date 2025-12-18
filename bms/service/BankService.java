package com.Assignment.bms.service;

import com.Assignment.bms.Model.Account;
import com.Assignment.bms.Repositry.BankRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static com.Assignment.bms.Repositry.BankRepository.*;

@Service
public class BankService {
    @Autowired
    BankRepository bankRepository;

    // account create and save
    public void createAccount(String name) {
        Account account = new Account(name);
        bankRepository.save(account);
    }

    public Account showBalanace(long accountno) {
        return bankRepository.findById(accountno).orElse(null);
    }
}
