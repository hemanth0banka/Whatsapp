package dto;

public class GroupChat extends Chat {
    private String admin;
    private String name;
    GroupChat(String id,String admin,String name){
        super(id);
        this.admin = admin;
        this.name = name;
    }

    String getAdmin(){
        return this.admin;
    }

    String getName(){
        return this.name;
    }

    public boolean isAdmin(String id){
        return this.admin.equals(id);
    }

    public boolean isMember(String id){
        return super.isMember(id);
    }

    public void setName(String name){
        this.name = name;
    }
}
