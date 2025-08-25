package com.task.task.controller;

import com.task.task.Greetings.Greet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingsImpl implements Greet {

    @GetMapping("/English")
    @Autowired
    public String EnglishGreeting() {
        return "Good Morning !";
    }

    @GetMapping("/Hindi")
    public String HindiGreeting() {
        return "नमस्ते !";
    }
}
