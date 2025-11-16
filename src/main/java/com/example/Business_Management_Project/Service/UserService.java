package com.example.Business_Management_Project.Service;

import com.example.Business_Management_Project.Repositors.UserRepository;
import com.example.Business_Management_Project.moduls.User;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public User createUser(User newUser) {
        return userRepository.save(newUser);
    }

    public List<User> findAllUser() {
        return userRepository.findAll();
    }

    public User updateUser(User newUser, Integer id) {
        newUser.setUserId(id);
        return userRepository.save(newUser);
    }



}
