package com.example.demo.service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.ApiResponse;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final  UserRepository userRepo;

    public UserService(UserRepository userRepo){
        this.userRepo = userRepo;
    }
    public User createUser(User user){
        return this.userRepo.save(user);
    }

    public List<User> getAllUsers(){
        return this.userRepo.findAll();
    }
    // 👉 GET BY ID
    public User getUserById(Long id) {
        Optional<User> user = this.userRepo.findById(id);
        return user.orElse(null);
    }
    public ApiResponse updateUser(Long id, User newUser) {
        User existingUser = this.userRepo.findById(id).orElse(null);
        if(existingUser !=null){
            existingUser.setName(newUser.getName());
            existingUser.setAge(newUser.getAge());
            User updatedUser = this.userRepo.save(existingUser);
            return new ApiResponse("User updated successfully", updatedUser);
        }
        return null;
    }
    /*public ApiResponse updateUserDetail(Long id, User newUser) {
        User existingUser = this.userRepo.findById(id).orElseThrow(
                () => new ResourceNotFoundException("user not found."));
        existingUser.setName(newUser.getName());
        existingUser.setAge(newUser.getAge());
        User updatedUser = this.userRepo.save(existingUser);
        return new ApiResponse("User updated successfully", updatedUser);
    }*/

    public String deleteUser(Long id){
        this.userRepo.deleteById(id);
        return  "User deleted successfully.";
    }
    public List<User> searchUserByName(String name){
        return this.userRepo.findByNameContaining(name);
        /* User user = this.userRepo.findByName(name);
        return new ApiResponse("User found successfully", user);*/
    }
}
