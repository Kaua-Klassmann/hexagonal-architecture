package com.example.acesso.api.domain.entities;

import java.util.UUID;

public class Visitant {
    private UUID id;
    private String rg;
    private UUID personId;

    public Visitant() {
    }

    public Visitant(UUID id, String rg, UUID personId) {
        this.id = id;
        this.rg = rg;
        this.personId = personId;
    }

    public UUID getId() {
        return this.id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getRg() {
        return this.rg;
    }

    public void setRg(String rg) {
        this.rg = rg;
    }

    public UUID getPersonId() {
        return this.personId;
    }

    public void setPersonId(UUID personId) {
        this.personId = personId;
    }
}
