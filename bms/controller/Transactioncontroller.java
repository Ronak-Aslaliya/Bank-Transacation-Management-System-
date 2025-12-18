package com.Assignment.bms.controller;

import com.Assignment.bms.Model.Transaction;
import com.Assignment.bms.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("transaction")
public class Transactioncontroller {
    @Autowired
    TransactionService transactionService;

    @PostMapping("Withdraw")
    public String withdraw(@RequestHeader("acno")long acno,
                           @RequestHeader("amount")long amount){
        return transactionService.withdraw(acno,amount);
    }

    @PostMapping("Deposite")
    public String deposite(@RequestHeader("acno")long acno,
                           @RequestHeader("amount")long amount){
        return transactionService.deposite(acno,amount);
    }
    @PutMapping("Transfer")
    public String transfer(@RequestHeader("facno")long facno,
                           @RequestHeader("sacno")long sacno,
                           @RequestHeader("amount")long amount){
        return transactionService.transfer(facno,sacno,amount);
    }

    @GetMapping("statment")
    public List<Transaction> getTransactionHistory(@RequestHeader("acno")long acno){
        return transactionService.getTransactionHistory(acno);
    }
}
