package com.codexdei.springboot.client.controllers;

import com.codexdei.springboot.client.models.Message;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
public class AppController {

    @GetMapping("/authorized")
    public Map<String, String> authorized(@RequestParam String code){
        return Collections.singletonMap("code", code);
    }

    @GetMapping("/list")
    public List<com.codexdei.springboot.client.models.Message> list(){
        return Collections.singletonList(new Message("Test list"));
    }

    @PostMapping("/create")
    public Message create(@RequestBody Message message){
        System.out.println("mensaje guardado: " + message);
        return message;
    }

    @PostMapping("/logout")
    public Message logout(){
        System.out.println("logout: Ok");
        return new Message("logout");
    }
}
