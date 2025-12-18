package com.Assignment.bms.controller;

import com.Assignment.bms.Model.Account;
import com.Assignment.bms.service.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Bank")
public class bankcontroller {
    @Autowired
    private BankService bankservice;

    @PostMapping("/open")
    public void createAccount(@RequestBody Account account) {
        bankservice.createAccount(account.getName());
    }
    @GetMapping("/balance")
    public Account getAccount(@RequestHeader(value = "accno")long accountno){
        return bankservice.showBalanace(accountno);
    }
}
