package org.chaitanya.journalentries.controller;

import org.chaitanya.journalentries.model.JournalEntry;
import org.chaitanya.journalentries.model.User;
import org.chaitanya.journalentries.service.JournalEntryServices;
import org.chaitanya.journalentries.service.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/users/{userName}/journal")
public class JournalEntryController {
    @Autowired
    JournalEntryServices  journalEntryServices;
    
    @PostMapping
    public  JournalEntry createJournalEntryForUser(@PathVariable String userName,@RequestBody JournalEntry journalEntry){
        return journalEntryServices.craeteJournal(userName, journalEntry);
    }
    
    @GetMapping
    public List<JournalEntry> getJournalEntry(@PathVariable String userName){
        return journalEntryServices.getALlUserJournal(userName);
    }

    @PutMapping("/{journalId}")
    public JournalEntry updateJournalEntry(@PathVariable String journalId,@RequestBody JournalEntry journalEntry){
        return  journalEntryServices.updateJournal(journalId,journalEntry);

    }
    @DeleteMapping("/{journalID}")
    public boolean deleteJournalEntry(@PathVariable String journalID,@PathVariable String userName){
        return journalEntryServices.deleteJournalById(journalID,userName);
    }

}
