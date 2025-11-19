package org.chaitanya.journalentries.controller;


import org.chaitanya.journalentries.model.User;
import org.chaitanya.journalentries.service.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    UserServices userServices;

    @PostMapping
    public User createUserForJournalEntries(@RequestBody User userData){
        return userServices.createUser(userData);

    }


    @GetMapping("/{userName}")
    public User getUserByUserName(@PathVariable String userName){
        return userServices.showUserByUserName(userName);
    }

    @PutMapping("/{userName}")
    public User updateUserByUserName(@PathVariable String userName,@RequestBody User userData){


        return userServices.updateUserByUserName(userName,userData);
    }
@DeleteMapping("/{userName}")
    public Boolean deleteUserByUserName(@PathVariable String userName){
        return userServices.deleteUserByUserName(userName);
}

}
