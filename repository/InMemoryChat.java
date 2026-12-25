package repository;

import repositoryInterface.ChatRepository;
import java.util.*;
import dto.*;

public class InMemoryChat implements ChatRepository{
    Map<String,Chat> chats;
    InMemoryChat(){
        chats = new HashMap<>();
    }

    public void save(Chat chat){
        chats.put(chat.getId(),chat);
    }
    public Chat findById(String id){
        return chats.get(id);
    }
}
