package com.parampreet.JournalApplication.repository;


import com.parampreet.JournalApplication.entity.JournalEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JournalRepository extends MongoRepository<JournalEntity,String> {
}
