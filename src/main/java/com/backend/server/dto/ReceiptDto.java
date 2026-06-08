package com.backend.server.dto;

import java.util.Date;

public class ReceiptDto {

    private String account;
    private double amount;
    private Date date;
    private String type;
    private String status;

    public ReceiptDto() {
    }

    public ReceiptDto(String account, double amount) {
        this.account = account;
        this.amount = amount;
    }

    public ReceiptDto(String account, double amount, Date date, String type, String status) {
        this.account = account;
        this.amount = amount;
        this.date = date;
        this.type = type;
        this.status = status;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ReceiptDto{" +
                "account='" + account + '\'' +
                ", amount=" + amount +
                ", date=" + date +
                ", type='" + type + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
