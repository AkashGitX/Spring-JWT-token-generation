package com.akash.freshsecurity.controller;

import com.akash.freshsecurity.model.FreshUser;
import com.akash.freshsecurity.service.JwtService;
import com.akash.freshsecurity.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private JwtService jwtService;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    private UserService userService;

    @PostMapping("register")
    public FreshUser register(@RequestBody FreshUser freshUser) {
        return userService.saveUser(freshUser);


    }

    @PostMapping("login")
    public String login(@RequestBody FreshUser freshUser) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(freshUser.getPassword(),freshUser.getUsername()));
        if (authentication.isAuthenticated()) {
            return jwtService.generateToken(freshUser.getUsername());
        }
        else{
            return "fail";
        }

    }
/*
    @GetMapping("register")
    public String register(){
        return "register";
    }*/
}
