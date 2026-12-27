package org.example.fileconversionservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import org.example.fileconversionservice.status.OutboxStatus;

import java.time.Instant;
import java.util.UUID;

@Getter
@Entity
@Table(name = "outbox")
public class OutboxEvent {
    @Column
    @Id
    private UUID eventId;

    @Column(nullable = false)
    private UUID taskId;

    protected OutboxEvent() {

    }

    public OutboxEvent(UUID eventId, UUID taskId, Instant createdAt) {
        this.taskId = taskId;
        this.eventId = eventId;
        this.createdAt = createdAt;
    }

    @Column(nullable = false)
    private String topic;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String payload;

    @Column(nullable = false)
    private OutboxStatus status = OutboxStatus.PENDING;

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    @Column
    private Instant sentAt;
}

