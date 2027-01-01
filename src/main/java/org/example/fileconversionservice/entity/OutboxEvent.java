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

    public OutboxEvent(UUID eventId, UUID taskId, String topic, String payload) {
        this.taskId = taskId;
        this.eventId = eventId;
        this.payload = payload;
        this.topic = topic;
    }

    @Column(nullable = false)
    private String topic;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String payload;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private OutboxStatus status = OutboxStatus.PENDING;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Column
    private Instant sentAt;

    public void markSent() {
        if (this.status == OutboxStatus.SENT) {
            return;
        }

        this.status = OutboxStatus.SENT;
        this.sentAt = Instant.now();
    }
}

