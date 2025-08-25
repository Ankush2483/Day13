package com.task.task.Service;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Component
public class MessageService {

    @GetMapping("/bean")
    public String MyBeans(){
        return "messageService";
    }
}
