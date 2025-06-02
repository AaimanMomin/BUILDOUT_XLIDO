package com.crio.xlido.repositories;

import java.util.*;
import com.crio.xlido.entities.User;

public class UserRepository implements IUserRepository {
    private final Map<Long,User> userMap = new HashMap<>();
    private Long autoIncrementId = 1L;

    @Override
    public User save(String email, String password){
        User user = new User(autoIncrementId,email,password);
        userMap.put(autoIncrementId, user);
        autoIncrementId++;
        return user;
    }

    @Override
    public Optional<User> findById(Long id){
        return Optional.ofNullable(userMap.get(id));
    }

    @Override
    public List<User> findAll(){
        return new ArrayList<>(userMap.values());
    }
}
