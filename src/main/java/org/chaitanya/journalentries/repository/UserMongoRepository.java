package org.chaitanya.journalentries.repository;

import org.bson.types.ObjectId;
import org.chaitanya.journalentries.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserMongoRepository extends MongoRepository <User, ObjectId> {
    User findUserByUserName(String userName);
}