package com.backend.server.repositories;

import com.backend.server.models.Account;
import com.backend.server.models.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountRepo extends JpaRepository<Account,Integer> {
    Account findByAccountNumber(String accountNo);

    List<Account> findAllByUser(Users user);
}
