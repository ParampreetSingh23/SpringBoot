package com.parampreet.JournalApplication.controllers;

import com.parampreet.JournalApplication.entity.JournalEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/journal")
public class JournalController {
//    Map<Long, JournalEntity> journalEntries = new HashMap<>();
//    @GetMapping("/all")
//    public List<JournalEntity> getAllEntry(){
//        return new ArrayList<>(journalEntries.values());
//    }
//    @PostMapping("/add")
//    public boolean addEntry(@RequestBody JournalEntity myEntry){
//        journalEntries.put(myEntry.getId(),myEntry);
//        return true;
//    }
//    @PutMapping("/update/{id}")
//    public boolean updateEntry(@PathVariable long id,@RequestBody JournalEntity myEntry){
//        journalEntries.put(id,myEntry);
//        return true;
//    }
//    @DeleteMapping("/delete/{id}")
//    public JournalEntity deleteOne(@PathVariable long id){
//       return journalEntries.remove(id);
//    }
}
