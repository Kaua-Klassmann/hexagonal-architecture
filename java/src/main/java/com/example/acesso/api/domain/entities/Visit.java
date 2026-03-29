package com.example.acesso.api.domain.entities;

import java.time.LocalDateTime;
import java.util.UUID;

public class Visit {
    private UUID id;
    private LocalDateTime dateTime;
    private UUID residentId;
    private UUID visitantId;

    public Visit() {
    }

    public Visit(UUID id, LocalDateTime dateTime, UUID residentId, UUID visitantId) {
        this.id = id;
        this.dateTime = dateTime;
        this.residentId = residentId;
        this.visitantId = visitantId;
    }

    public UUID getId() {
        return this.id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getDateTime() {
        return this.dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public UUID getResidentId() {
        return this.residentId;
    }

    public void setResidentId(UUID residentId) {
        this.residentId = residentId;
    }

    public UUID getVisitantId() {
        return this.visitantId;
    }

    public void setVisitantId(UUID visitantId) {
        this.visitantId = visitantId;
    }
}
