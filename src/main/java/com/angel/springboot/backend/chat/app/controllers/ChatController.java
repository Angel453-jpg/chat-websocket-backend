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

    private final String[] colors = {
            "#EF4444", // red-500 - Rojo vibrante
            "#3B82F6", // blue-500 - Azul brillante
            "#10B981", // green-500 - Verde esmeralda
            "#EC4899", // pink-500 - Rosa/magenta
            "#F97316", // orange-500 - Naranja fuerte
            "#8B5CF6", // purple-500 - Púrpura
            "#F59E0B", // amber-500 - Amarillo dorado
            "#06B6D4", // cyan-500 - Cian
            "#14B8A6", // teal-500 - Verde azulado
            "#6366F1"  // indigo-500 - Índigo
    };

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
        } else if (message.getType().equals("LEAVE_USER")) {
            message.setText("ha salido del chat");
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
