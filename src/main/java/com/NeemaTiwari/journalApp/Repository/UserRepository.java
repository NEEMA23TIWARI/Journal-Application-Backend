package com.NeemaTiwari.journalApp.Repository;

import com.NeemaTiwari.journalApp.Entity.JournalEntry;
import com.NeemaTiwari.journalApp.Entity.User;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository  extends MongoRepository<User,ObjectId> {
    User findByUserName(String userName);

}
