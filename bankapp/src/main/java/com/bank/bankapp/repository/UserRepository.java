package com.bank.bankapp.repository;


import com.bank.bankapp.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository <Users, Long> {

    Users findByUsername(String username);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}

//findBy..
//existsBy..
//countBy..
//deleteBy..
