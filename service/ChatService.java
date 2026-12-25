package service;

import repositoryInterface.ChatRepository;
import dto.*;
import java.util.*;

public class ChatService {
    ChatRepository repository;
    public ChatService(ChatRepository repository){
        this.repository =  repository;
    }

    public Chat getById(String id){
        return repository.findById(id);
    }

    public Chat createChat(String id1,String id2){
        Chat chat = new PersonalChat(UUID.randomUUID().toString());
        repository.save(chat);
        chat.addMember(id1);
        chat.addMember(id2);
        return chat;
    }
}
