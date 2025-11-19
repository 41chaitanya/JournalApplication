package org.chaitanya.journalentries.repository;

import org.bson.types.ObjectId;
import org.chaitanya.journalentries.model.JournalEntry;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface JournalEntryMongoRepository extends MongoRepository <JournalEntry, ObjectId> {
    List<JournalEntry> id(ObjectId id);

    JournalEntry findById(String journalID);

    void deleteById(String journalID);
}
