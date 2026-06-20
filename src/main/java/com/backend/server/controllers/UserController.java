package com.backend.server.controllers;

import com.backend.server.dto.GetUserDto;
import com.backend.server.models.Users;
import com.backend.server.services.AccountService;
import com.backend.server.services.UserPrinciples;
import com.backend.server.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Users users){
        try{
            return new ResponseEntity<>(userService.register(users), HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Users users){
        try{
            return new ResponseEntity<>(userService.verify(users), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.UNAUTHORIZED);
        }
    }

    @PostMapping("/get_user")
    public ResponseEntity<?> getUser(@RequestBody GetUserDto user){
        try{
            return new ResponseEntity<>(userService.getUser(user.getMobile()), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/get_all_users")
    public List<Users> getUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("/search_user/{mobile}")
    public  ResponseEntity<?> searchUsers(@PathVariable String mobile){
        try {
            return new ResponseEntity<>(userService.searchUsers(mobile),HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }
}
