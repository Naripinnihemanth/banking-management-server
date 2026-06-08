package com.backend.server.services;

import com.backend.server.models.Users;
import com.backend.server.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AuthService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Users users=userRepo.findByMobile(username) ;

        if (users==null){
            throw new UsernameNotFoundException("User Not found");
        }


        return new UserPrinciples(users);
    }
}
