package com.demo.services;

import org.springframework.stereotype.Service;

import com.demo.model.User;
import com.google.firebase.database.DatabaseReference;

@Service
public class FServiceFirebase {

    private final DatabaseReference database;

    public FServiceFirebase(FirebaseService firebaseService) {
        // Just reuse the database reference from your Firebase service
        this.database = firebaseService.getDatabase();
    }

    public void saveUser(User user) {
        String userId = database.push().getKey();
        user.setId(userId);
        database.child(userId).setValueAsync(user);
    }
}