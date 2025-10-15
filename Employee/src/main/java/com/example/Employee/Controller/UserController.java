package com.example.Employee.Controller;


import com.example.Employee.Entity.User;
import com.example.Employee.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin("*")
@RestController
public class UserController {

    @Autowired
    UserService userService;



    @GetMapping("/")
    public List<User> getAllUser(){
         return  userService.getAllUser();

    }

    @PostMapping("/")
    public String addUser(@RequestBody User user){
        userService.addUser(user);
        return "submitted successfully";

    }

}
