package org.chaitanya.journalentries.service;

import org.bson.types.ObjectId;
import org.chaitanya.journalentries.model.JournalEntry;
import org.chaitanya.journalentries.model.User;
import org.chaitanya.journalentries.repository.JournalEntryMongoRepository;
import org.chaitanya.journalentries.repository.UserMongoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JournalEntryServices {
    @Autowired
    JournalEntryMongoRepository journalEntryMongoRepository;
    @Autowired
    UserMongoRepository userMongoRepository;
    @Autowired
    UserServices userServices;

    public JournalEntry craeteJournal(String userName, JournalEntry journalEntryData){
//        fetch user
        User user = userServices.showUserByUserName(userName);
//        journal save in journam entries
        JournalEntry saved = journalEntryMongoRepository.save(journalEntryData);
//        add db ref
        user.getJournalEntries().add(saved);
//        updateUser
        userMongoRepository.save(user);

        return saved;
    }

    public List <JournalEntry> getALlUserJournal(String userName){
        User user = userServices.showUserByUserName(userName);
        return user.getJournalEntries();
    }
    public JournalEntry updateJournal(String journalID, JournalEntry journalEntryData){
        try {
            JournalEntry byId = journalEntryMongoRepository.findById(journalID);
            byId.setTitle(journalEntryData.getTitle());
            byId.setContent(journalEntryData.getContent());
            JournalEntry saved = journalEntryMongoRepository.save(byId);
            return saved;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Boolean deleteJournalById(String journalID,String userName){
        User userData = userServices.showUserByUserName(userName);
        ObjectId idToRemove = new ObjectId(journalID);
        userData.getJournalEntries().removeIf(x->x.getId().equals(idToRemove));
        userMongoRepository.save(userData);
        journalEntryMongoRepository.deleteById(idToRemove);
        return true;
    }



}
