package com.angel.springboot.backend.chat.app.controllers;

import com.angel.springboot.backend.chat.app.models.Message;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.util.Date;

@Controller
public class ChatController {

    @MessageMapping("/message")
    @SendTo("/chat/message")
    public Message receiveMessage(@Payload Message message) {
        message.setDate(new Date().getTime());
        message.setText("Recibido por el broker: " + message.getText());
        return message;
    }

}
