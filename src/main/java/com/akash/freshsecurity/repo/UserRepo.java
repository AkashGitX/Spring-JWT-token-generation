package com.akash.freshsecurity.repo;

import com.akash.freshsecurity.model.FreshUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<FreshUser,Integer> {

    FreshUser findByUsername(String username);
}
