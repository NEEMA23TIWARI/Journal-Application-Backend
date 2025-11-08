package com.NeemaTiwari.journalApp.Service;

import com.NeemaTiwari.journalApp.Entity.JournalEntry;
import com.NeemaTiwari.journalApp.Repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;



    public void saveEntry(JournalEntry journalEntry){
        journalEntryRepository.save(journalEntry);

    }


    // for getMapping to get all journal entries

    public List<JournalEntry> getAll(){
        return  journalEntryRepository.findAll();   // findAll() method is inside mongoDb repository itself


    }

    // to get journal entries by id

    public  Optional<JournalEntry> findById(ObjectId id){
        return  journalEntryRepository.findById(id);

    }

    // to delete the journal entries
    public  void deleteById(ObjectId id){
        journalEntryRepository.deleteById(id);
    }


}
