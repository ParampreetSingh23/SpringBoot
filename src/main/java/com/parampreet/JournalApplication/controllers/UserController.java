package com.parampreet.JournalApplication.controllers;

import com.parampreet.JournalApplication.entity.UserEntity;
import com.parampreet.JournalApplication.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")

public class UserController {
    @Autowired
    public UserService userService ;
    @GetMapping("/all")
    public List<UserEntity> getAllUser(){
        return userService.getAllUser();
    }
    @PostMapping("/create")
    public void createUser(@RequestBody UserEntity user){
        userService.saveUser(user);
    }
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable ObjectId id){
        userService.deleteUser(id);
    }
}
