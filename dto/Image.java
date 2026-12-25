package dto;

import java.time.LocalDateTime;
import enums.*;

public class Image extends Message{
    private String url;
    Image(String id,String sender,String chat, LocalDateTime stamp,Type type,String content){
        super(id,sender,chat,stamp,type);
        this.url = content;
    }
    String getUrl(){
        return this.url;
    }
}

