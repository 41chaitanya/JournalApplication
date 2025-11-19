package org.chaitanya.journalentries.service;

import org.bson.types.ObjectId;
import org.chaitanya.journalentries.model.User;
import org.chaitanya.journalentries.repository.UserMongoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class UserServices {
    @Autowired
    UserMongoRepository userMongoRepository;

    public User createUser (User userData){
        return userMongoRepository.save(userData);
    }
   public  User showUserByUserName(String userName){
        return userMongoRepository.findUserByUserName(userName);
   }
   public User  updateUserByUserName(String  userName, User userData){
       User userByUserName = userMongoRepository.findUserByUserName(userName);
       if (userByUserName!=null){
           userByUserName.setEmail(userData.getEmail());
           userByUserName.setPassword(userData.getPassword());
       }else{
           return null;
       }
       return userMongoRepository.save(userByUserName);
   }

   public Boolean deleteUserByUserName(String userName){
       User userByUserName = userMongoRepository.findUserByUserName(userName);
       ObjectId id = userByUserName.getId();
       userMongoRepository.deleteById(id);
       return true;



   }





}


