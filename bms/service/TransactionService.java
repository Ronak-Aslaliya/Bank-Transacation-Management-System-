package com.Assignment.bms.service;

import com.Assignment.bms.Model.Account;
import com.Assignment.bms.Model.Transaction;
import com.Assignment.bms.Model.Transactiontype;
import com.Assignment.bms.Repositry.BankRepository;
import com.Assignment.bms.Repositry.TransactionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {
    @Autowired
    private TransactionRepo transactionRepo;

    @Autowired
    private BankRepository bankRepository;

    public String withdraw(long acno, long amount) {
        Account account = bankRepository.findById(acno).orElse(null);

        if(account==null){
            return "Account is not found";
        }
        if(account.getBlance()<amount){
            return "Insufficient balance!";
        }

        // Deduct balance
        account.setBlance(account.getBlance() - amount);
        bankRepository.save(account);

        // Create and save transaction record
        Transaction transaction = new Transaction(acno,Transactiontype.WITHDRAW, amount);
        transactionRepo.save(transaction);

        return "Withdrawal successful! New Balance: ₹" + account.getBlance();
    }

    public String deposite(long acno, long amount) {
        Account account = bankRepository.findById(acno).orElse(null);

        if(account==null){
            return "Account is not found";
        }
//        if(account.getBlance()<amount){
//            return "Insufficient balance!";
//        }

        // Deduct balance
        account.setBlance(account.getBlance() + amount);
        bankRepository.save(account);

        // Create and save transaction record
        Transaction transaction = new Transaction(acno,Transactiontype.DEPOSIT, amount);
        transactionRepo.save(transaction);

        return "Deposite successful! New Balance: ₹" + account.getBlance();
    }

    public String transfer(long facno, long sacno, long amount) {
        Account account = bankRepository.findById(facno).orElse(null);
        Account account2 = bankRepository.findById(sacno).orElse(null);
        if(account2==null||account==null){
            return "Account is not found";
        }
        if(account.getBlance()<amount){
            return "Insufficient balance!";
        }

        withdraw(facno,amount);
        deposite(sacno,amount);
        return "Rs. "+amount+" successfully Transfer from "+facno+" to "+sacno+".";
    }

    public List<Transaction> getTransactionHistory(long acno) {
        return  transactionRepo.findByAcno(acno);
    }
}
