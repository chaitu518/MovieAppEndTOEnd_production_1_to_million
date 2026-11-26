package com.project.service;

import com.project.config.PasswordEncoder;
import com.project.dto.UserRequestDto;
import com.project.exception.UserNotFoundException;
import com.project.model.User;
import com.project.repo.UserRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;


@Service
public class UserService {
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    public UserService(PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }
    public String loginUser(@RequestBody UserRequestDto userRequestDto) throws UserNotFoundException {
        User user = UserRepo.getUserByEmail(userRequestDto.getEmail()).orElseThrow(() -> new UserNotFoundException("User not found with email: " + userRequestDto.getEmail()));
        if(!passwordEncoder.encoder().matches(userRequestDto.getPassword(), user.getHashedPassword())){
            throw new UserNotFoundException("Invalid password for email: " + userRequestDto.getEmail());
        }
        return jwtService.generateToken(user.getEmail());
    }
    public User  getUserById(Long id) throws UserNotFoundException {
        return UserRepo.getUserById(id).orElseThrow(()->new UserNotFoundException("User not found with id "+id));

    }
    public User getUserByEmail(String email) throws UserNotFoundException {
        return UserRepo.getUserByEmail(email).orElseThrow(()->new UserNotFoundException("User not found with email "+email));
    }
    public User addUser(UserRequestDto userRequestDto){
        User user = new User();
        user.setEmail(userRequestDto.getEmail());
        user.setHashedPassword(passwordEncoder.encoder().encode(userRequestDto.getPassword()));
        return UserRepo.addUser(user);
    }
    public void removeUser(Long id) throws UserNotFoundException {
        User user = UserRepo.getUserById(id).orElseThrow(()->new UserNotFoundException("User not found Id: "+id));
        UserRepo.removeUser(user);
    }
}