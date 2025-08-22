package com.akash.freshsecurity.service;

import com.akash.freshsecurity.model.FreshUser;
import com.akash.freshsecurity.repo.UserRepo;
import jakarta.persistence.Access;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo repo;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public FreshUser saveUser(FreshUser freshUser) {
        freshUser.setPassword(encoder.encode(freshUser.getPassword()));
        return repo.save(freshUser);
    }
}
