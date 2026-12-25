package repository;

import dto.*;
import java.util.*;
import repositoryInterface.*;

public class InMemoryUser implements UserRepository{

    Map<String,User> users;

    InMemoryUser() {
        users = new HashMap<>();
    }

    public void save(User user) {
        users.put(user.getId(),user);
    }

    public void delete(String id) {
        users.remove(id);
    }

    Map<String,User> getUsers() {
        return Collections.unmodifiableMap(users);
    }

    public User findById(String id){
        return users.get(id);
    }

    public User findByPhone(int phone){
        User user = null;
        for(User x : users.values()){
            if(x.getPhone() == phone){
                user = x;
                break;
            }
        }
        return user;
    }

    public List<User> findByName(String name){
        List<User> li = new ArrayList<>();
        for(User user : users.values()) if(user.getName().equals(name)) li.add(user);
        return li;
    }
}
