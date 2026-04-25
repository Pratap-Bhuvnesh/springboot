package com.example.demo.dto;

public class UserResponseDto {
    private Long id;
    private String name;

    public UserResponseDto(){}
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
