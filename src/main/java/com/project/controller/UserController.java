package com.project.controller;

import com.project.dto.LoginResponseDto;
import com.project.dto.UserRequestDto;
import com.project.dto.UserResponseDto;
import com.project.exception.UserNotFoundException;
import com.project.model.User;
import com.project.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody UserRequestDto userRequestDto) throws UserNotFoundException {
        return ResponseEntity.status(HttpStatus.OK).body(new LoginResponseDto(userService.loginUser(userRequestDto)));
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id) throws UserNotFoundException {
        User user = userService.getUserById(id);
        return ResponseEntity.status(HttpStatus.FOUND).body(new UserResponseDto(user.getId(), user.getEmail()));
    }
    @PostMapping
    public ResponseEntity<UserResponseDto> addUser(@RequestBody UserRequestDto userRequestDto){
        User user = userService.addUser(userRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new UserResponseDto(user.getId(), user.getEmail()));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeUser(@PathVariable Long id) throws UserNotFoundException {
        userService.removeUser(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
