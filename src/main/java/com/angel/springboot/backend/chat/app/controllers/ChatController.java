package com.angel.springboot.backend.chat.app.controllers;

import com.angel.springboot.backend.chat.app.models.Message;
import com.angel.springboot.backend.chat.app.services.MessageService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.Date;
import java.util.Random;

@Controller
public class ChatController {

    private final String[] colors = {"red", "blue", "green", "magenta", "orange", "purple", "yellow"};

    private final MessageService messageService;

    private final SimpMessagingTemplate webSocket;

    public ChatController(@Qualifier("messageServiceMongoImpl") MessageService messageService, SimpMessagingTemplate webSocket) {
        this.messageService = messageService;
        this.webSocket = webSocket;
    }

    @MessageMapping("/message")
    @SendTo("/chat/message")
    public Message receiveMessage(@Payload Message message) {
        message.setDate(new Date().getTime());

        if (message.getType().equals("NEW_USER")) {
            message.setColor(this.colors[new Random().nextInt(colors.length)]);
            message.setText("Nuevo Usuario");
        } else {
            messageService.saveMessage(message);
        }

        return message;
    }

    @MessageMapping("/writing")
    @SendTo("/chat/writing")
    public String isWriting(String username) {
        return username.concat(" esta escribiendo ...");
    }

    @MessageMapping("/history")
    public void getHistoryMessages(String clientId) {
        webSocket.convertAndSend("/chat/history/".concat(clientId), messageService.findAll());
    }
}
