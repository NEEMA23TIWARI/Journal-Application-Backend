package com.NeemaTiwari.journalApp.Controller;

import com.NeemaTiwari.journalApp.Entity.JournalEntry;
import com.NeemaTiwari.journalApp.Service.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/Journal")     // this adds mapping to entire class

public class journalEntryController {

    @Autowired

    private JournalEntryService journalEntryService;


    @GetMapping()    // now its endpoint becomes journalabc
    public ResponseEntity<?> getAll(){
        List<JournalEntry> all= journalEntryService.getAll();

        // service ko controller call krega
        if(all!=null && all.isEmpty()){
            return new ResponseEntity<>(all,HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public  ResponseEntity<JournalEntry> createJournalEntry(@RequestBody JournalEntry myEntry){

        try{
            myEntry.setDate(LocalDateTime.now());
            journalEntryService.saveEntry(myEntry);
            //return myEntry;
            return new ResponseEntity<>(myEntry,HttpStatus.CREATED);

        }
       catch (Exception e){
            return  new ResponseEntity<>(HttpStatus.BAD_REQUEST);

       }
    }

    // find journal entry by id
    @GetMapping("id/{myId}")
    public ResponseEntity<JournalEntry> getJournalEntryById(@PathVariable ObjectId myId){
        // service is being called here
       Optional<JournalEntry> journalEntry = journalEntryService.findById(myId);
       if(journalEntry.isPresent()){
           return  new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
       }
       return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @DeleteMapping("id/{myId}")
    public ResponseEntity<?> deleteJournalEntryById(@PathVariable ObjectId myId){
        journalEntryService.deleteById(myId);
        return  new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("id/{id}")
    public ResponseEntity<?> modifyJournalEntryById(@PathVariable ObjectId id,@RequestBody JournalEntry newEntry){
        JournalEntry old =journalEntryService.findById(id).orElse(null);
        if(old != null){
            old.setTitle(newEntry.getTitle() != null && !newEntry.getTitle().equals("") ? newEntry.getTitle() : old.getTitle());
            old.setContent(newEntry.getContent()!=null && !newEntry.equals("") ? newEntry.getContent(): old.getContent());
            journalEntryService.saveEntry(old);
            return  new ResponseEntity<>(old,HttpStatus.OK);
        }

        return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}

