package dto;

import java.time.LocalDateTime;
import java.util.*;
import enums.*;

public abstract class Message {

    private String id;
    private LocalDateTime timeStamp;
    private Map<String,Status> status;
    private String sender;
    private String chat;
    private Type type;

    Message(String id,String sender,String chat, LocalDateTime stamp,Type type){
        this.id = id;
        this.timeStamp = stamp;
        this.status = new HashMap<>();
        this.sender = sender;
        this.chat = chat;
        this.type = type;
    }

    String getId(){
        return this.id;
    }

    LocalDateTime getStamp(){
        return this.timeStamp;
    }

    Map<String,Status> getStatus(){
        return Collections.unmodifiableMap(this.status);
    }

    String getChat(){
        return this.chat;
    }

    String getSender(){
        return this.sender;
    }

    boolean isSender(String sender){
        return this.sender.equals(sender);
    }

    Type getType(){
        return this.type;
    }

}
