package com.demo.services;

import org.springframework.stereotype.Service;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

@Service
public class FirebaseService {

    private final DatabaseReference database;

    public FirebaseService() {
        this.database = FirebaseDatabase.getInstance("https://springboottest-9fed7-default-rtdb.firebaseio.com/").getReference("users");
    }

    public DatabaseReference getDatabase() {
        return database;
    }
}