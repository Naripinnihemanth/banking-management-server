package com.backend.server.repositories;

import com.backend.server.models.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<Users,Integer> {
    Users findByMobile(String mobile);

    Users findById(long id);

    @Query("FROM Users a WHERE a.mobile like %:mobile%")
    List<Users> search(@Param("mobile") String mobile);
}
