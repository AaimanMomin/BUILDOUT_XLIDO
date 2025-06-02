package com.crio.xlido.repositories;

import java.util.*;
import com.crio.xlido.entities.User;

public interface IUserRepository {

    public User save(String email, String password);

    public Optional<User> findById(Long id);

    public List<User> findAll();
}
