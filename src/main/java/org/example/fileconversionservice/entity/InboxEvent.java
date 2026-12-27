package org.example.fileconversionservice.entity;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Entity
@Table(name = "inbox")
public class InboxEvent {

    @Column
    @Id
    private UUID eventId;

    @Column(nullable = false, updatable = false)
    private Instant receivedAt = Instant.now();

    protected InboxEvent() {
    }

    public InboxEvent(UUID eventId) {
        this.eventId = eventId;
    }
}
