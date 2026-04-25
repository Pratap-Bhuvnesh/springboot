package com.example.demo.controllers;

import com.example.demo.dto.UserResponseDto;
import com.example.demo.model.ApiResponse;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import jakarta.validation.Valid;

@RestController
public class UserController {

    private final UserService userService;
    public UserController(UserService userService){
        this.userService = userService;
    }
    @PostMapping("/user")
    public  String createUser(@Valid @RequestBody User user){
        //return user;
        return  "Name is "+user.getName()+" Age is "+user.getAge();
    }

    @PostMapping("/userdetail")
    public User detailUser(@RequestBody User user){
        user.setName(user.getName().toUpperCase());
        return user;
    }
    @PostMapping("/userdetailusingservice")
    public User detailUserUsingService(@Valid @RequestBody User user){
        user.setName(user.getName().toUpperCase());
        return this.userService.createUser(user);
    }
    @PostMapping("/users")
    public ResponseEntity<?> createUserr(@Valid @RequestBody User user) {
        User savedUser = this.userService.createUser(user);
        return ResponseEntity.ok(savedUser);
    }
    @GetMapping("users")
    /*public List<User> users(){
        return this.userService.getAllUsers();
    }*/
    public ResponseEntity<Page<UserResponseDto>> users(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        return ResponseEntity.ok(this.userService.getAllUsers(page, size, sortBy, direction));
    }
        // 👉 GET USER BY ID
        @GetMapping("/users/{id}")
        public User getUser(@PathVariable Long id) {
            return userService.getUserById(id);
        }
        /*public UserResponseDto getUser(@PathVariable Long id) {
            System.out.println("Value: " + id);
            return userService.getUserById(id);
        }*/

    @PutMapping("updateuser/{id}")
    public ApiResponse updateUser(@PathVariable Long id, @Valid  @RequestBody User user){
        return userService.updateUser(id,user);
    }
   /* @PutMapping("updateuserdetail/{id}")
    public ApiResponse updateUserDetail(@PathVariable Long id, @RequestBody User user){
        return userService.updateUserDetail(id,user);
    }*/



    @DeleteMapping("deleteuse/{id}")
    public String deleteUser(@PathVariable Long id){
        return userService.deleteUser(id);
    }

    @GetMapping("/users/name/{name}")
    public List<User> getUsersByName(@PathVariable String name) {
        return userService.searchUserByName(name);
    }
}
