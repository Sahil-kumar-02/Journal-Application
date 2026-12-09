package org.example.journalApplication.Repository;

import org.bson.types.ObjectId;
import org.example.journalApplication.Entity.JournalEntry;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JournalEntryRepository extends MongoRepository<JournalEntry, ObjectId> {

}
