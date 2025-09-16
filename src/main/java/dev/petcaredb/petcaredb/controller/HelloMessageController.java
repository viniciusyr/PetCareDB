package dev.petcaredb.petcaredb.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloMessageController {

    @GetMapping("/hello")
    public String hello(){
        return "This is PetCareDB API";
    }
}
