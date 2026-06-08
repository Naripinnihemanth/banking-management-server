package com.backend.server.repositories;

import com.backend.server.models.Transactions;
import com.backend.server.models.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepo extends JpaRepository<Transactions,Integer> {
    @Query("from Transactions t where t.account.user= :user")
    List<Transactions> findAllTransactions(Users user);

}
