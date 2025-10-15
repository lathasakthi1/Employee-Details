package com.example.Employee.Service;

import com.example.Employee.Entity.LoginUser;
import com.example.Employee.Repository.LoginRepository;
import org.aspectj.weaver.ast.And;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Optional;
@Service
public class LoginService {

    @Autowired
    private LoginRepository loginRepository;

    public LoginUser createUser(LoginUser loginUser) {
        return loginRepository.save(loginUser);
    }

    public LoginUser getUserBYId(Long id){
        return loginRepository.findById(id).orElseThrow(()-> new RuntimeException("User not found"));

    }


}
