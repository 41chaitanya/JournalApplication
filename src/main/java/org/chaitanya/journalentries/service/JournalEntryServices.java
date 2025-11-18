package org.chaitanya.journalentries.service;

import org.chaitanya.journalentries.model.JournalEntry;
import org.chaitanya.journalentries.repository.JournalEntryMongoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JournalEntryServices {
    @Autowired
    private JournalEntryMongoRepository journalEntryMongoRepository;

//    insert one entry
//S save(S entity);
    public JournalEntry createAJournal(JournalEntry myEntry){
        return journalEntryMongoRepository.save(myEntry);
    }

//    insert multiple entries in bulk (for testing )
//Iterable<S> saveAll(Iterable<S> entities);
    public List <JournalEntry> createMulJournals(List <JournalEntry> allEntries){
        return journalEntryMongoRepository.saveAll(allEntries);

    }

//    fetch all entries
//Iterable<T> findAll();

    public List <JournalEntry> getAllEntries(){
        return journalEntryMongoRepository.findAll();
    }
//    fetch by id
//findById(ID id);
    public JournalEntry getEntryById(String id){
        return journalEntryMongoRepository.findById(id).orElse(null);
    }

//    update by id

//    no default update use save to achive this

//    delete by id
//void deleteById(ID id);
    public void deleteEntryById(String id){
        journalEntryMongoRepository.deleteById(id);

    }
}
