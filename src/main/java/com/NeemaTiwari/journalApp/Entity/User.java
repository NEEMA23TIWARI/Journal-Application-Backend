package com.NeemaTiwari.journalApp.Entity;

import lombok.Data;
import lombok.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "users")
@Data
public class User {
    @Id
    private ObjectId id;

    @Indexed(unique = true)    // it will not get automatically true , we have to write in application.properties to make it enable
    @NonNull
    private String userName;
    @NonNull
    private String password;

    // linking users collection with journal entries
    // here using annotation @DBref we have linked JournalEntry with users collection

    @DBRef
    private List<JournalEntry> journalEntries=new ArrayList<>();
}
