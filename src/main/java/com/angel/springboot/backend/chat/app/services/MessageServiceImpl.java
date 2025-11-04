package com.angel.springboot.backend.chat.app.services;

import com.angel.springboot.backend.chat.app.models.Message;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MessageServiceImpl implements MessageService {

    private final List<Message> messages = new ArrayList<>();

    @Override
    public List<Message> findAll() {
        return messages;
    }

    @Override
    public void saveMessage(Message message) {
        messages.add(message);
    }
}
