package service;

import dto.*;
import repositoryInterface.*;

import java.util.*;

public class UserService {

    UserRepository repository;

    UserService(UserRepository repository) {
        this.repository = repository;
    }

    User register(String name, String email, int phone) {
        if (repository.findByPhone(phone) != null)
            throw new IllegalArgumentException(" ");
        User user = new User(UUID.randomUUID().toString(), name, email, phone);
        repository.save(user);
        return user;
    }

    List<User> findByName(String name) {
        return repository.findByName(name);
    }

    User getUser(String id) {
        return repository.findById(id);
    }
}
