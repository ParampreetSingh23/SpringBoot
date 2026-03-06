package com.parampreet.JournalApplication.repository;

import com.parampreet.JournalApplication.entity.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<UserEntity,String> {

    UserEntity findByUsername(String username);
}
