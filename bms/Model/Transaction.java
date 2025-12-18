package com.Assignment.bms.Model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="tranction")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="tid")
    private int tid;
    @Column(name="accno")
    private long accno;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Transactiontype type;

    @Column(nullable = false)
    private double tamount;

    @Column(nullable = false)
    private LocalDateTime date;

    public Transaction(){}

    public Transaction( long accno, Transactiontype type, double tamount) {
        this.accno = accno;
        this.type = type;
        this.tamount = tamount;
        this.date=LocalDateTime.now();
    }

    //getter and setter method
    public int getTid() {
        return tid;
    }

    public void setTid(int tid) {
        this.tid = tid;
    }

    public long getAccno() {
        return accno;
    }

    public void setAccno(long accno) {
        this.accno = accno;
    }

    public Transactiontype getType() {
        return type;
    }

    public void setType(Transactiontype type) {
        this.type = type;
    }

    public double getTamount() {
        return tamount;
    }

    public void setTamount(double tamount) {
        this.tamount = tamount;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}
