package com.example.Employee.Repository;

import com.example.Employee.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRopository extends JpaRepository<User, Integer> {

}
