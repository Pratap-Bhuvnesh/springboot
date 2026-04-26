package com.example.demo.service;

import com.example.demo.dto.LoginRequestDto;
import com.example.demo.dto.LoginResponseDto;
import com.example.demo.dto.UserRequestDTO;
import com.example.demo.dto.UserResponseDto;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.ApiResponse;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final  UserRepository userRepo;

    @Autowired
    private ModelMapper mapper;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepo){
        this.userRepo = userRepo;
    }
    public User createUser(User user){
        return this.userRepo.save(user);
    }


    public Page<UserResponseDto> getAllUsers(int page, int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<User> users = this.userRepo.findAll(pageable);

        return users.map(user -> mapper.map(user, UserResponseDto.class));
    }
    // 👉 GET BY ID
    public User getUserById(Long id) {
        Optional<User> user = this.userRepo.findById(id);
        return user.orElseThrow(() -> new ResourceNotFoundException("User not found. Id does not exist in database table."));
    }
    /*public UserResponseDto  getUserById(Long id) {
        User user = this.userRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return mapper.map(user, UserResponseDto.class);
    }*/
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

     public UserResponseDto createAdvanceUserService(UserRequestDTO dto) {
       User user = mapper.map(dto,User.class);
       user.setPassword(passwordEncoder.encode(dto.getPassword()));
       User savedUser = this.userRepo.save(user);
       return mapper.map(savedUser,UserResponseDto.class);
    }

    public ResponseEntity<?> loginAdvanceUserService(LoginRequestDto data){
        User userDetail = this.userRepo.findByEmail(data.getEmail());
        if(userDetail == null){
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ApiResponse("User not found", null));
            //return new ApiResponse("User not found", null);
        }
        if(passwordEncoder.matches(data.getPassword(), userDetail.getPassword())){
            String token = jwtUtil.generateToken(userDetail.getEmail(),userDetail.getRole());

            UserResponseDto userDto = mapper.map(userDetail, UserResponseDto.class);

            LoginResponseDto responseData = new LoginResponseDto(token, userDto);
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(new ApiResponse("Login Successful", responseData));
            //return new ApiResponse("Login Successful", mapper.map(userDetail,UserResponseDto.class));
        }
        return ResponseEntity
                .status(HttpStatus.EXPECTATION_FAILED)
                .body(new ApiResponse("Invalid Password", data));
    }
    public List<UserResponseDto> getAllUsersService() {
        List<User> users = this.userRepo.findAll();
        return users.stream()
                .map(user -> mapper.map(user, UserResponseDto.class))
                .collect(Collectors.toList());
    }
}
