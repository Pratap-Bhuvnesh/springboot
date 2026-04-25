package com.example.demo.controllers;

import com.example.demo.dto.LoginRequestDto;
import com.example.demo.dto.UserRequestDTO;
import com.example.demo.dto.UserResponseDto;
import com.example.demo.model.ApiResponse;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdvanceUserController {
    private final UserService userService;

    public AdvanceUserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("advance-create-user")
    public UserResponseDto createAdvanceUser(@Valid @RequestBody UserRequestDTO user){
        UserResponseDto savedUser = this.userService.createAdvanceUserService(user);
        return savedUser;
        //System.out.println("Name ji: " + user);
        //return "ok";
    }
    @PostMapping("advance-login-user")
    public ResponseEntity<?> loginAdvanceUser(@Valid @RequestBody LoginRequestDto data){
        return this.userService.loginAdvanceUserService(data);
    }
}
