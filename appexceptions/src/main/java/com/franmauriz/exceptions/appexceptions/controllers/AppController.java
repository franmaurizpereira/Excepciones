package com.franmauriz.exceptions.appexceptions.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.franmauriz.exceptions.appexceptions.exceptions.UserNotFoundException;
import com.franmauriz.exceptions.appexceptions.models.domain.User;
import com.franmauriz.exceptions.appexceptions.services.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/app")
public class AppController {

    @Autowired
    private UserService service;

    @GetMapping("/error")
    public String index(){
        int value = 100 / 0;
        //int value =Integer.parseInt("4");
        System.out.println(value);
        return "ok 200";
    }

    @GetMapping("/show/{id}")
    public User show(@PathVariable(name="id") Long id) {
        User user = service.findById(id);
        if(user == null){
            throw new UserNotFoundException("User not found in the api");
        }
        return user;
    }
    

    
}
