package com.angel.springboot.backend.chat.app.services;

import com.angel.springboot.backend.chat.app.models.Message;

import java.util.List;

public interface MessageService {

    List<Message> findAll();

    void saveMessage(Message message);

}
