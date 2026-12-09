package org.example.journalApplication.Repository;

import org.bson.types.ObjectId;
import org.example.journalApplication.Entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId> {
    User findByUserName(String username);

    void deleteByUserName(String name);
}
