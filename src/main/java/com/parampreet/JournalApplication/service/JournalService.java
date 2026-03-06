package com.parampreet.JournalApplication.service;

import com.parampreet.JournalApplication.entity.JournalEntity;
import com.parampreet.JournalApplication.entity.UserEntity;
import com.parampreet.JournalApplication.repository.JournalRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class JournalService {
    @Autowired
    public JournalRepository journalRepository;
    @Autowired
    public UserService userService;
    public void saveEntry(JournalEntity entry,ObjectId userID){
        UserEntity user = userService.getOneUser(userID).orElse(null);
        JournalEntity saved = journalRepository.save(entry);
        user.getJournalEntries().add(saved);
        userService.saveUser(user);
    }
    public List<JournalEntity> getAll(){
        return journalRepository.findAll();
    }
    public Optional<JournalEntity> getById(ObjectId id){
        return journalRepository.findById(String.valueOf(id));
    }
    public void deleteOne(ObjectId id){
        journalRepository.deleteById(String.valueOf(id));

    }
    public boolean update(ObjectId id , JournalEntity entry){
        JournalEntity oldEntry = getById(id).orElse(null);
        if(oldEntry!=null){
            if(entry.getTitle()!=null)
            oldEntry.setTitle(entry.getTitle());
            oldEntry.setContent(entry.content);

        }
        journalRepository.save(oldEntry);
        return true;
    }

}
