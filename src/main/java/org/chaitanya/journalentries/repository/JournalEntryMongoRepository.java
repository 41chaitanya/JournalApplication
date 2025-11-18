package org.chaitanya.journalentries.repository;

import org.chaitanya.journalentries.model.JournalEntry;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JournalEntryMongoRepository extends MongoRepository <JournalEntry,String> {
}
