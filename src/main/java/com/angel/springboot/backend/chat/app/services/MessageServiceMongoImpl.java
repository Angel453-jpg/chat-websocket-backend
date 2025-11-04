package com.angel.springboot.backend.chat.app.services;

import com.angel.springboot.backend.chat.app.models.Message;
import com.angel.springboot.backend.chat.app.repositories.MessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageServiceMongoImpl implements MessageService {

    private final MessageRepository messageRepository;

    public MessageServiceMongoImpl(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }


    @Override
    public List<Message> findAll() {
        return messageRepository.findFirst10ByOrderByDateAsc();
    }

    @Override
    public void saveMessage(Message message) {
        messageRepository.save(message);
    }
}
