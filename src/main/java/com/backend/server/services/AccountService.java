package com.backend.server.services;

import com.backend.server.dto.ReceiptDto;
import com.backend.server.dto.TransactionMetaDto;
import com.backend.server.dto.UserAccountDto;
import com.backend.server.models.Account;
import com.backend.server.models.Transactions;
import com.backend.server.models.Users;
import com.backend.server.repositories.AccountRepo;
import com.backend.server.repositories.TransactionRepo;
import com.backend.server.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class AccountService {

    @Autowired
    private UserRepo userRepo;
    @Autowired
    private AccountRepo accountRepo;
    @Autowired
    private TransactionRepo transactionRepo;
    @Autowired
    private UserService userService;

    public Account createAccount(@RequestBody Account account,String mobile){
        Users user = userRepo.findByMobile(mobile);
        account.setUser(user);
        account.setAccount_number(generateAccountNumber());
        return accountRepo.save(account) ;
    }

    private String generateAccountNumber() {
        return "ACC" + System.currentTimeMillis();
    }

    public Account getAccount(String accountNo){
        Account account = accountRepo.findByAccountNumber(accountNo);
        if (account==null){
            throw new UsernameNotFoundException("Enter valid account details");
        }else {
            return account;
        }
    }

    public UserAccountDto getAccountDetails(Account account) {
        UserAccountDto userAccountDto = new UserAccountDto();
        userAccountDto.setUserId(account.getUser().getId());
        userAccountDto.setName(account.getUser().getName());
        userAccountDto.setEmail(account.getUser().getEmail());
        userAccountDto.setRole(account.getUser().getRole());
        userAccountDto.setAccountNumber(account.getAccount_number());
        userAccountDto.setType(account.getType());
        userAccountDto.setBalance(account.getBalance());
        userAccountDto.setStatus(account.getStatus());
        return userAccountDto;
    }
    public List<Account> getAll(){
        return accountRepo.findAll();
    }

    @Transactional
    public ReceiptDto transaction(TransactionMetaDto meta) {

            Account receiverAccount = getAccount(meta.getReceiverAccount());
            Account senderAccount = getAccount(meta.getSenderAccount());
            Transactions transactions = new Transactions();
        if (receiverAccount != null && senderAccount != null) {
            debit(senderAccount, meta.getAmount());
            deposit(receiverAccount, meta.getAmount());
            return new ReceiptDto(meta.getReceiverAccount(), meta.getAmount(), new Date(),"RECEIVER","SUCCESS");
        } else {
            throw new UsernameNotFoundException("enter valid account numbers");
        }
    }
    @Transactional
    public void debit(Account account,double amount){
        if (account!=null && account.getBalance()>0){
            account.setBalance(account.getBalance()- amount);
            accountRepo.save(account);
            transactionRepo.save(new Transactions(account, amount, "DEBITED", new Date(), "SUCCESS"));
        }else {
            transactionRepo.save(new Transactions(account, amount, "DEBITED", new Date(), "FAILED"));
            throw new UsernameNotFoundException("Founds not found !");
        }
    }

    @Transactional
    public Transactions deposit(Account account,double amount){
        account.setBalance(account.getBalance()+ amount);
        accountRepo.save(account);
        return transactionRepo.save(new Transactions(account, amount, "CREDITED", new Date(), "SUCCESS"));
    }
    @Transactional
    public ReceiptDto withdraw(ReceiptDto meta){
        Account accountToUpdate = getAccount(meta.getAccount());
        if (accountToUpdate.getBalance() > 0 && accountToUpdate.getBalance() > meta.getAmount()) {
            accountToUpdate.setBalance(accountToUpdate.getBalance() - meta.getAmount());
            accountToUpdate = accountRepo.save(accountToUpdate);
        } else {
            return new ReceiptDto(accountToUpdate.getAccount_number(), accountToUpdate.getBalance(), new Date(), "WITHDRAW", "FAILED");
        }
        return new ReceiptDto(accountToUpdate.getAccount_number(),accountToUpdate.getBalance(),new Date(),"WITHDRAW","SUCCESS");
    }

    public List<Account> getUserAccounts(Users user) {
        return accountRepo.findAllByUser(user);
    }

    public List<Transactions> getTransactions(Users user) {
//        List<Account> accounts = getUserAccount(user);

        return transactionRepo.findAllTransactions(user);
    }

    public int getOtp(String accountNumber) {
            Account account = getAccount(accountNumber);
            if (account==null){
                throw new UsernameNotFoundException("incorrect account number");
            }
            else {
                return ThreadLocalRandom.current().nextInt(1000, 10000);
            }
    }
}
