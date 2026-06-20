package com.backend.server.services;

import com.backend.server.models.Users;
import com.backend.server.repositories.AccountRepo;
import com.backend.server.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.PrivateKey;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtService jwtService;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);

    @Autowired
    private AccountRepo accountRepo;

    public Users register(Users users){
        String email = users.getEmail();
        String name = email.substring(0, email.indexOf('@'));
        users.setUsername(name);
        users.setPassword(encoder.encode(users.getPassword()));
        return userRepo.save(users);
    }

    public String verify(Users user) {
        Authentication authentication =
                authenticationManager
                        .authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
        if (authentication.isAuthenticated()){
            return jwtService.generateKey(user.getUsername());
        }
        return "";
    }

    public List<Users> getAllUsers() {
        return userRepo.findAll();
    }

    public Users getUser(String mobile) {
        Users user = userRepo.findByMobile(mobile);
        user.setPassword(null);
        return user;
    }
    public List<Users> searchUsers(String mobile) {
        List<Users> users = userRepo.search(mobile);
        for (Users user:users){
            user.setPassword(null);
//            if (validateUser(user)){
//                users.remove(user);
//            }
        }
        return users;
    }

    private boolean validateUser(Users user) {
        return accountRepo.isHaveDefault(user).isEmpty();
    }
}
