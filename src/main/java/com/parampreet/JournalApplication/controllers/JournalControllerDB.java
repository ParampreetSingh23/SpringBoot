    package com.parampreet.JournalApplication.controllers;

    import com.parampreet.JournalApplication.entity.JournalEntity;
    import com.parampreet.JournalApplication.entity.UserEntity;
    import com.parampreet.JournalApplication.service.JournalService;
    import com.parampreet.JournalApplication.service.UserService;
    import org.bson.types.ObjectId;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    import java.util.List;
    import java.util.Optional;

    @RestController
    @RequestMapping("/journal")
    public class JournalControllerDB {
        @Autowired
        public JournalService journalService;
        @Autowired
        public UserService userService;
        @GetMapping("/{userID}")
        public List<JournalEntity> getAllEntry(@PathVariable ObjectId userID){
            Optional<UserEntity> user = userService.getOneUser(userID);
            return  user.get().getJournalEntries();
        }

        @PostMapping("/{userID}")
        public boolean addEntry(@RequestBody JournalEntity myEntry ,@PathVariable ObjectId userID){
            journalService.saveEntry(myEntry,userID);
            return  true;
        }
        @PutMapping("/update/{id}")
        public boolean updateEntry(@PathVariable ObjectId id, @RequestBody JournalEntity myEntry){
           journalService.update(id,myEntry);
           return true;
        }
        @DeleteMapping("/delete/{id}")
        public boolean deleteOne(@PathVariable ObjectId id){
           journalService.deleteOne(id);
           return true;

        }
    }
