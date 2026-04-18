package com.example.demo.controllers;

import com.example.demo.model.ApiResponse;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class UserController {

    private final UserService userService;
    public UserController(UserService userService){
        this.userService = userService;
    }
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
    @PostMapping("/userdetailusingservice")
    public User detailUserUsingService(@RequestBody User user){
        user.setName(user.getName().toUpperCase());
        return this.userService.createUser(user);
    }

    @GetMapping("users")
    public List<User> users(){
        return this.userService.getAllUsers();
    }

    // 👉 GET USER BY ID
    @GetMapping("/users/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.getUserById(id);
    }
    @PutMapping("updateuser/{id}")
    public ApiResponse updateUser(@PathVariable Long id, @RequestBody User user){
        return userService.updateUser(id,user);
    }

    @DeleteMapping("deleteuse/{id}")
    public String deleteUser(@PathVariable Long id){
        return userService.deleteUser(id);
    }

    /*public ApiResponse searchUserByName(String name){
        User user = this.userRepo.findByName(name);
        return new ApiResponse("User found successfully", user);
    }*/
    @GetMapping("/users/name/{name}")
    public List<User> getUsersByName(@PathVariable String name) {
        return userService.searchUserByName(name);
    }
}
