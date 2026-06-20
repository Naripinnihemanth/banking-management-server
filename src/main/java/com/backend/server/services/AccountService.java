package com.backend.server.services;

import com.backend.server.dto.ReceiptDto;
import com.backend.server.dto.SetDefaultDto;
import com.backend.server.dto.TransactionMetaDto;
import com.backend.server.dto.UserAccountDto;
import com.backend.server.models.Account;
import com.backend.server.models.Transactions;
import com.backend.server.models.Users;
import com.backend.server.repositories.AccountRepo;
import com.backend.server.repositories.TransactionRepo;
import com.backend.server.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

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
        if (!varifyAccount(account.getType(),user)){
            return accountRepo.save(account) ;
        }else {
            throw new RuntimeException("one user cant have multiple "+account.getType()+" accounts.");
        }
    }

    private boolean varifyAccount(String type, Users user) {
        List<Account> accounts = getUserAccounts(user);
        for (Account account: accounts){
            if (account.getType().equals(type)){
                return true;
            }
        }
        return false;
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
            debit(senderAccount,receiverAccount , meta.getAmount());
            return new ReceiptDto(meta.getReceiverAccount(), meta.getAmount(), new Date(),"RECEIVER","SUCCESS");
        } else {
            throw new UsernameNotFoundException("enter valid account numbers");
        }
    }
    @Transactional
    public void debit(Account from,Account to ,double amount){
        if (from!=null && from.getBalance()>0){
            from.setBalance(from.getBalance()- amount);
            accountRepo.save(from);
            transactionRepo.save(new Transactions(from, to, amount, "DEBITED", new Date(), "SUCCESS"));
            deposit(to, from, amount);
        }else {
            transactionRepo.save(new Transactions(from, to, amount, "DEBITED", new Date(), "FAILED"));
            throw new RuntimeException("Founds not found !");
        }
    }

    @Transactional
    public Transactions deposit(Account to, Account from, double amount) {
        to.setBalance(to.getBalance() + amount);
        accountRepo.save(to);
        return transactionRepo.save(new Transactions(to, from, amount, "CREDITED", new Date(), "SUCCESS"));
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

    public List<Account> searchAccount(String data) {
        return accountRepo.searchByAccount(data);
    }

    public String setDefault(SetDefaultDto data) {
        try{
            Account account = getAccount(data.getAccount());
            List<Account> accountList = getUserAccounts(account.getUser());
            for (Account acc:accountList){
                if (acc.isDefault()){
                    acc.setDefault(false);
                    accountRepo.save(acc);
                }
            }
            account.setDefault(true);
            accountRepo.save(account);
            return data.getAccount().substring(12)+" is default account now ";
        } catch (Exception e) {
            throw new RuntimeException("server not responding");
        }

    }

    public Object getDefault(String mobile) {
        try{
            Users user = userRepo.findByMobile(mobile);
            List<Account> accountList = getUserAccounts(user);
            if (!accountList.isEmpty()){
                for (Account account:accountList){
                    if (account.isDefault()){
                        return account;
                    }
                }
                return accountList.getFirst();
            }else {
                throw new RuntimeException("user didn't have any account");
            }
        } catch (Exception e) {
            throw new UsernameNotFoundException("user didn't have any account");
        }
    }
}

