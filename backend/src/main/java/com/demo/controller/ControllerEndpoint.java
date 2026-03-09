package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.User;
import com.demo.services.FServiceFirebase;

@RestController
@RequestMapping("/users")
public class ControllerEndpoint {

    @Autowired
    private FServiceFirebase firebaseService;

    @PostMapping("/register")
    public String registerUser(@RequestBody User user) {
        firebaseService.saveUser(user);
        return "Usuario registrado con éxito";
    }
}