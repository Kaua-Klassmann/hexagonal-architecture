package com.example.acesso.api.domain.entities;

import java.util.UUID;

public class User {
    private UUID id;
    private String email;
    private String password;
    private boolean isAdmin;
    private UUID personId;

    public User() {
    }

    public User(UUID id, String email, String password, boolean isAdmin, UUID personId) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.isAdmin = isAdmin;
        this.personId = personId;
    }

    public UUID getId() {
        return this.id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean getIsAdmin() {
        return this.isAdmin;
    }

    public void setIsAdmin(boolean isAdmin) {
        this.isAdmin = isAdmin;
    }

    public UUID getPersonID() {
        return this.personId;
    }

    public void setPersonId(UUID personId) {
        this.personId = personId;
    }
}
