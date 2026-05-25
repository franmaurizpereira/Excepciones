package com.franmauriz.exceptions.appexceptions.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/app")
public class AppController {

    @GetMapping("/error")
    public String index(){
        int value = 100 / 0;
        //int value =Integer.parseInt("4");
        System.out.println(value);
        return "ok 200";
    }
}
