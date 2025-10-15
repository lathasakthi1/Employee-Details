package com.example.Employee.Service;


import com.example.Employee.Entity.User;
import com.example.Employee.Repository.UserRopository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

@Autowired
UserRopository repo;
    public List<User> getAllUser() {
        return repo.findAll();


    }

    public void addUser(User user) {
        repo.save(user);
    }
}
