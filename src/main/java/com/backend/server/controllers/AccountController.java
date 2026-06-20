package com.backend.server.controllers;

import com.backend.server.dto.*;
import com.backend.server.models.Account;
import com.backend.server.models.Transactions;
import com.backend.server.models.Users;
import com.backend.server.repositories.AccountRepo;
import com.backend.server.repositories.UserRepo;
import com.backend.server.services.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/account")
@CrossOrigin
public class AccountController {

    @Autowired
    private AccountService accountService;

    @RequestMapping("/create_account/{mobile}")
    public ResponseEntity<?> createAccount(@RequestBody Account account, @PathVariable String mobile){
        try{
            return new ResponseEntity<>(accountService.createAccount(account, mobile), HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
    @GetMapping("/get_all_accounts")
    public List<Account> getAll(){
        return accountService.getAll();
    }

    @GetMapping("/get_account_details/{account}")
    public ResponseEntity<?> getAccountDetails(@PathVariable String account){
        try{
            return new ResponseEntity<>(accountService.getAccountDetails(accountService.getAccount(account)), HttpStatus.OK);
        } catch (Exception e) {
            ErrorDto error = new ErrorDto(e.getMessage());
            return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
        }
    }
    @PostMapping("/get_account")
    public ResponseEntity<?> getAccount(@RequestBody Users user){
        try {
            return new ResponseEntity<>(accountService.getUserAccounts(user), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/transfer")
    public ResponseEntity<?> transaction(@RequestBody TransactionMetaDto meta){
        System.out.println(meta);
        try {
            return new ResponseEntity<>(accountService.transaction(meta), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
//    @PostMapping("/deposit")
//    public ResponseEntity<?> deposit(@RequestBody ReceiptDto meta){
//
//        try {
//            Account receicerAccount = accountService.getAccount(meta.getAccount());
//            return new ResponseEntity<>(accountService.deposit(receicerAccount, meta.getAmount()), HttpStatus.OK);
//        } catch (Exception e) {
//            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
//        }
//    }
//    @PostMapping("/withdraw")
//    public ResponseEntity<?> withdraw(@RequestBody ReceiptDto meta){
//        try {
//            return new ResponseEntity<>(accountService.withdraw(meta), HttpStatus.OK);
//        } catch (Exception e) {
//            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
//        }
//    }
    @GetMapping("/get_otp/{accountNumber}")
    public ResponseEntity<?> getOtp(@PathVariable String accountNumber){
        try{
            return new ResponseEntity<>(accountService.getOtp(accountNumber), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    @RequestMapping("/get_transactions")
    public List<Transactions> getTransactions(@RequestBody Users user){
        return accountService.getTransactions(user);
    }
    @GetMapping("/search/{data}")
    public List<Account> accountSearch(@PathVariable String data){
        return accountService.searchAccount(data);
    }

    @PostMapping("/set_default")
    public ResponseEntity<?> setDefault(@RequestBody SetDefaultDto data){
        try {
            return new ResponseEntity<>(accountService.setDefault(data), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/get_default/{mobile}")
    public ResponseEntity<?> getDefault(@PathVariable String mobile){
        try{
            return new ResponseEntity<>(accountService.getDefault(mobile),HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }

}
