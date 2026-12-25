package dto;

import java.time.LocalDateTime;
import enums.*;

public class Text extends Message{
    
    private String content;

    Text(String id,String sender,String chat, LocalDateTime stamp,Type type,String content){
        super(id,sender,chat,stamp,type);
        this.content = content;
    }

    String getContent(){
        return this.content;
    }
}
