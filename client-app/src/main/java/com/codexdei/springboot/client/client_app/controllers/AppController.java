package com.codexdei.springboot.client.client_app.controllers;

import com.codexdei.springboot.client.client_app.models.Message;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
public class AppController {

    @GetMapping("/list")
    public List<Message> list(){

        return Collections.singletonList(new Message("Test list"));
    }

    @PostMapping("/create")
    public Message create(@RequestBody Message message){

        System.out.println("Mensaje guardado: " + message);

        return message;
    }

    public Map<String, String> authorized(@RequestParam String code){

        return Collections.singletonMap("code",code);
    }
}
