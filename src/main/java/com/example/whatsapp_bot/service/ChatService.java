package com.example.whatsapp_bot.service;

import org.springframework.stereotype.Service;

@Service
public class ChatService {

    public String generateReply(String message) {
        if (message == null || message.trim().isEmpty()) {
            return "Please send a valid message.";
        }

        switch (message.toLowerCase()) {
            case "hi":
                return "Hello 👋";
            case "bye":
                return "Goodbye 👋";
            case "how are you":
                return "I'm doing great! 😊";
            default:
                return "Sorry, I didn't understand that.";
        }
    }
}