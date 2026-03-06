package com.parampreet.JournalApplication.service;

import com.parampreet.JournalApplication.entity.UserEntity;
import com.parampreet.JournalApplication.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component

public class UserDetailService implements UserDetailsService {
    @Autowired
    public UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user  = userRepository.findByUsername(username);
        if(user!=null){
            UserDetails userDetails =  (UserDetails) UserEntity.builder().username(user.getUsername()).password(user.getPassword()).roles(List.of(user.getRoles().toArray(new String[0]))).build();
            return userDetails;
        }

        throw new UsernameNotFoundException(
                "User not found: " + username);
    }
    }



