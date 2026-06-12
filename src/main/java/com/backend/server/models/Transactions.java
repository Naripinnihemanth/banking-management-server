package com.backend.server.models;

import com.backend.server.dto.UserAccountDto;
import jakarta.persistence.*;

import java.util.Date;

@Entity
public class Transactions {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "account")
    private Account account;

    @ManyToOne
    @JoinColumn(name="involved")
    private Account involved;

    private double amount;
    private String type;
    private Date date;
    private String status;

    public Transactions() {
    }

    public Transactions( Account account,Account involved , double amount, String type, Date date, String status) {
        this.account = account;
        this.involved = involved;
        this.amount = amount;
        this.type = type;
        this.date = date;
        this.status = status;
    }

    public Transactions(double amount) {
        this.amount = amount;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }



    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Account getInvolved() {
        return involved;
    }

    public void setInvolved(Account involved) {
        this.involved = involved;
    }

    @Override
    public String toString() {
        return "Transactions{" +
                "id=" + id +
                ", account=" + account +
                ", amount=" + amount +
                ", type='" + type + '\'' +
                ", date=" + date +
                ", status='" + status + '\'' +
                '}';
    }
}
