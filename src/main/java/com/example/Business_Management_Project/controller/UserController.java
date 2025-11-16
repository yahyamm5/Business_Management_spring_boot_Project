package com.example.Business_Management_Project.controller;

import com.example.Business_Management_Project.Service.UserService;
import com.example.Business_Management_Project.moduls.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v3/Users")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/add_user")
    public ResponseEntity<User> CreateNewUser(@RequestBody User newUser) {
        return new ResponseEntity<User>(userService.createUser(newUser), HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<User>> FindAllUsers() {
        return new ResponseEntity<List<User>>(userService.findAllUser(), HttpStatus.FOUND);
    }

    @GetMapping("/update/{user_id}")
    public ResponseEntity<User> updatedUser(@RequestBody User user,@RequestParam Integer id) {
        return new ResponseEntity<User>(userService.updateUser(user,id), HttpStatus.CREATED);
    }
}
