package com.Assignment.bms.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Random;

@Entity
@Table(name = "account2")
public class Account {
    @Id
    @Column
    private long accountno;
    @Column
    private String name;
    @Column
    private double blance;

    public Account(String name) {
        this.accountno = generateUniqueAccountNumber();
        this.name = name;
        this.blance = 10000.00;
    }

    public Account() {
    }

    private long generateUniqueAccountNumber() {
        Random random = new Random();
        return 1_000_000_000L + (long) (random.nextDouble() * 9_000_000_000L);
    }

    public void setAcconutno(long accountno) {
        this.accountno = accountno;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBlance(double blance) {
        this.blance = blance;
    }

    public long getAcconutno() {
        return accountno;
    }

    public String getName() {
        return name;
    }

    public double getBlance() {
        return blance;
    }

}
