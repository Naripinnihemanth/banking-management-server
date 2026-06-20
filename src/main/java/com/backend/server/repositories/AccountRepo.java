package com.backend.server.repositories;

import com.backend.server.models.Account;
import com.backend.server.models.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Repository
public interface AccountRepo extends JpaRepository<Account,Integer> {
    Account findByAccountNumber(String accountNo);

    List<Account> findAllByUser(Users user);

    @Query("FROM Account a WHERE a.accountNumber LIKE %:data% OR a.user.mobile LIKE %:data%")
    List<Account> searchByAccount(@Param("data") String data);

    @Query("from Account a where a.user=:user and a.type='SAVINGS'")
    Account getSavings(@Param("user") Users user);

    @Query("from Account a where a.user=:user and a.isDefault=true ")
    List<Account> isHaveDefault(Users user);
}
