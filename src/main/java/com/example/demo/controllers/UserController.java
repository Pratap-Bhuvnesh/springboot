package com.example.demo.controllers;

import com.example.demo.model.User;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @PostMapping("/user")
    public  String createUser(@RequestBody User user){
        //return user;
        return  "Name is "+user.getName()+" Age is "+user.getAge();
    }

    @PostMapping("/userdetail")
    public User detailUser(@RequestBody User user){
        user.setName(user.getName().toUpperCase());
        return user;
        //return  "Name is "+user.getName()+" Age is "+user.getAge();
    }
}
