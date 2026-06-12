package com.backend.server.dto;

public class SetDefaultDto {
    private String account;

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public SetDefaultDto(String account) {
        this.account = account;
    }

    @Override
    public String toString() {
        return "SetDefaultDto{" +
                "account='" + account + '\'' +
                '}';
    }
}
