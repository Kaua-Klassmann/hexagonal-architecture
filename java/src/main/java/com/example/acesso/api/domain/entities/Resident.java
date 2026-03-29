package com.example.acesso.api.domain.entities;

import java.util.UUID;

public class Resident {
    private UUID id;
    private String cpf;
    private String address;
    private String phone;
    private UUID personId;

    public Resident() {
    }

    public Resident(UUID id, String cpf, String address, String phone, UUID personId) {
        this.id = id;
        this.cpf = cpf;
        this.address = address;
        this.phone = phone;
        this.personId = personId;
    }

    public UUID getId() {
        return this.id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCpf() {
        return this.cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getAddress() {
        return this.address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public UUID getPersonId() {
        return this.personId;
    }

    public void setPersonId(UUID personId) {
        this.personId = personId;
    }
}
