package com.example.demo.model;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.annotation.processing.Generated;
import java.time.LocalDateTime;
import jakarta.validation.constraints.*;

@Entity
@EntityListeners(AuditingEntityListener.class)
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Role is required")
    //private String role= "USER";  // "USER" or "ADMIN"
    @Enumerated(EnumType.STRING)
    private Role role = Role.GUEST;

   /* @PrePersist
    public void setDefaultRole() {
        if (role == null) {
            role = Role.GUEST;
        }
    }*/

    @NotBlank(message = "email is required")
    private String email;

    @NotBlank(message = "password is required")
    private String password;

    @Min(value = 1, message = "Age must be greater than 0")
    private int age;

    @CreatedDate
    private LocalDateTime createdDate;

    @LastModifiedDate
    private LocalDateTime updatedDate;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getAge(){
        return  age;
    }

    public void setAge(int age){
        this.age = age;
    }

    public String getEmail(){
        return  email;
    }
    public void setEmail(String email){
        this.email = email;
    }

    public String getPassword(){
        return  password;
    }
    public void setPassword(String password){
        this.password = password;
    }

    public Role getRole(){
        return  role;
    }
    public void setRole(Role role){
        this.role = role;
    }

}
