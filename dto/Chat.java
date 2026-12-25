package dto;

import java.util.*;

public abstract class Chat {
    private String id;
    private Set<String> members;
    private List<Message> messages;
    
    Chat(String id){
        this.id = id;
        this.members = new HashSet<>();
        this.messages = new ArrayList<>();
    }

    public String getId(){
        return this.id;
    }

    public Set<String> getMembers(){
        return Collections.unmodifiableSet(this.members);
    }

    public List<Message> getMessages(){
        return Collections.unmodifiableList(this.messages);
    }

    public void addMember(String id){
        members.add(id);
    }

    public void removeMember(String id){
        members.remove(id);
    }

    public boolean isMember(String id){
        return members.contains(id);
    }

    void addMessage(Message message){
        messages.add(message);
    }

    void removeMessage(Message message){
        messages.remove(message);
    }
}
