package com.example.whatsapp_bot.controller;

import com.example.whatsapp_bot.model.MessageRequest;
import com.example.whatsapp_bot.model.MessageResponse;
import com.example.whatsapp_bot.service.ChatService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook")
public class WebhookController {

    @Autowired
    private ChatService chatService;

    @PostMapping
    public MessageResponse receiveMessage(@RequestBody MessageRequest request) {

        String incomingMessage = request.getMessage();

        // Logging message
        System.out.println("Received message: " + incomingMessage);

        String reply = chatService.generateReply(incomingMessage);

        return new MessageResponse(reply);
    }
}