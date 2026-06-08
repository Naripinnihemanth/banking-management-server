package com.backend.server.repositories;

import com.backend.server.models.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<Users,Integer> {
    Users findByMobile(String mobile);

    Users findById(long id);
}
