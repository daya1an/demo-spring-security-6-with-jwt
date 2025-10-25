package com.demo.security.spring_security_6.controller;

import com.demo.security.spring_security_6.entity.User;
import com.demo.security.spring_security_6.repository.UserRepository;
import com.demo.security.spring_security_6.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@RequestMapping("/user")
public class UserContoller {

    private final UserRepository userRepository;

    private final UserService userService;

    public UserContoller(UserRepository userRepository, UserService userService) {
        this.userRepository = userRepository;
        this.userService = userService;
    }

    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
//        return  userRepository.save(user);
        return userService.register(user);
    }

    @PostMapping("/login")
    public String loginUser(@RequestBody User user) {
//        User existingUser = userRepository.findByUsername(user.getUsername());
//        if (existingUser != null && existingUser.getPassword().equals(user.getPassword())) {
//            return "Login Successful";
//        } else {
//            return "Invalid Credentials";
//        }
        return userService.Verify(user);
    }

}
