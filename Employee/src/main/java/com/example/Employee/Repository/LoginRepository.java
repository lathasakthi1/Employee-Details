package com.example.Employee.Repository;

import com.example.Employee.Entity.LoginUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LoginRepository extends JpaRepository<LoginUser,Long> {
   Optional<LoginUser> findByUsername(String Username);
}