package com.backend.server.dto;


public class UserAccountDto {
    private long userId;
    private String name;
    private String email;
    private String role;
    private String accountNumber;
    private String type;
    private double balance;
    private String status;

    public UserAccountDto() {
    }

    public UserAccountDto(long userId, String name, String email, String role, String accountNumber, String type, double balance, String status) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.role = role;
        this.accountNumber = accountNumber;
        this.type = type;
        this.balance = balance;
        this.status = status;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }



    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
