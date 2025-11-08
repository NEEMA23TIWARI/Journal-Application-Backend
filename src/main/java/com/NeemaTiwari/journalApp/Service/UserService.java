package com.NeemaTiwari.journalApp.Service;

import com.NeemaTiwari.journalApp.Entity.User;
import com.NeemaTiwari.journalApp.Repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class UserService {
    @Autowired
    private UserRepository userRepository;



    public static User saveEntry(User user){
        return UserRepository.save(user);

    }


    // for getMapping to get all journal entries

    public static List<User> getAll(){
        return  UserRepository.findAll();   // findAll() method is inside mongoDb repository itself


    }

    // to get journal entries by id

    public Optional<User> findById(ObjectId id){
        return  UserRepository.findById(id);

    }

    // to delete the journal entries

    public  void deleteById(ObjectId id){
        UserRepository.deleteById(id);
    }

    public User findByUserName(String userName){
        return userRepository.findByUserName(userName);
    }


}


