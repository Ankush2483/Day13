package com.task.task.controller;

import org.springframework.web.bind.annotation.*;
@RestController
public class TaskController {
    @RequestMapping
    public String Message(){
        return "Hello Spring Boot !";
    }
    @GetMapping("/hello") // endpoints by /hello
    public String Msg(){
        return "Hello World !";
    }
}
