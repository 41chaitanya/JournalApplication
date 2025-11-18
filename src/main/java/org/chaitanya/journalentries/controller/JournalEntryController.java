package org.chaitanya.journalentries.controller;

import org.chaitanya.journalentries.model.JournalEntry;
import org.chaitanya.journalentries.service.JournalEntryServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {
    @Autowired
    private JournalEntryServices journalEntryServices;

//    get all
    @GetMapping
    public List <JournalEntry> getJournalEntries(){
        return journalEntryServices.getAllEntries();

    }
//    get by id
    @GetMapping("/{id}")
    public JournalEntry getJournalById(@PathVariable String id){
        return journalEntryServices.getEntryById(id);

    }
//    post one
    @PostMapping
    public JournalEntry createJournalEntry(@RequestBody JournalEntry myEntry){
        return journalEntryServices.createAJournal(myEntry);

    }
//    post multipe
    @PostMapping("/allE")
    public List <JournalEntry>postAllMultipleEntries(@RequestBody List <JournalEntry> entries ){
        return journalEntryServices.createMulJournals(entries);
    }
//    delete by id
    @DeleteMapping("/{id}")
    public String deleteEntryById(@PathVariable String id){
        return journalEntryServices.getEntryById(id) + "is deleated";

    }

}
