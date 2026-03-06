package com.parampreet.JournalApplication.service;

import com.parampreet.JournalApplication.entity.JournalEntity;
import com.parampreet.JournalApplication.entity.UserEntity;
import com.parampreet.JournalApplication.repository.UserRepository;
import org.apache.catalina.User;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
@Component
public class UserService {
    @Autowired
    public UserRepository userRepository;
    @Autowired
    public PasswordEncoder passwordEncoder;

    public void saveUser(UserEntity user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
    }
    public List<UserEntity> getAllUser(){
        return userRepository.findAll();
    }
    public Optional<UserEntity> getOneUser(ObjectId id){
        return userRepository.findById(String.valueOf(id));
    }
    public void deleteUser(ObjectId id){
        userRepository.deleteById(String.valueOf(id));
    }
 public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
 }

}
