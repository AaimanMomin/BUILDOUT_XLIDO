package com.crio.xlido.entities;

public class User {
    private final Long id;
    private final String email;
    private final String password;

    public User(Long id, String email, String password){
        this.id = id;
        this.email = email;
        this.password = password;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return "User [email=" + email + ", id=" + id + ", password=" + password + "]";
    }
    
}