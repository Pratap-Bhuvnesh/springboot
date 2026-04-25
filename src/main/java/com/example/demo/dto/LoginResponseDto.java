package com.example.demo.dto;
public class LoginResponseDto {
    private String token;
    private UserResponseDto user;

    public LoginResponseDto(String token, UserResponseDto user) {
        this.token = token;
        this.user = user;
    }

    public String getToken() { return token; }
    public UserResponseDto getUser() { return user; }
}