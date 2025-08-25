package com.task.task.Service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Configuration
public class MsgConfig {
    @GetMapping("/config")
    @Bean
    public String Msg(){
        return "msgConfiguration";
    }

}
