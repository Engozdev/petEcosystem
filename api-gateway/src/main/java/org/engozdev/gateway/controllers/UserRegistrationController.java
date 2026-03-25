package org.engozdev.gateway.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.engozdev.security.models.UserDto;
import org.engozdev.security.services.UserService;

@RestController
@RequestMapping("/registration")
public class UserRegistrationController {

    private final UserService userService;
    @Autowired
    public UserRegistrationController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserDto creation(@RequestBody UserDto userDto) {
        return userService.CreateUser(userDto);
    }
}