package com.NeemaTiwari.journalApp.Entity;

import lombok.Data;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Date;

@Document(collection = "journal_entries")
@Data
public class JournalEntry {

//    this is how our journal entry will look



    private ObjectId id;  // ObjectId is the datatype of mongodb database

     @NonNull
    private String title;

    private  String content;

    private LocalDateTime date;






}
