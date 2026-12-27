package org.example.fileconversionservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.example.fileconversionservice.status.ConversionStatus;

import java.time.Instant;
import java.util.UUID;

@Getter
@Entity
@Table(name = "conversion_task")
public class ConversionTask {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Setter
    @Column(nullable = false)
    private String sourceBucket;

    @Setter
    @Column(nullable = false)
    private String sourceObjectKey;

    @Setter
    private String resultBucket;

    @Setter
    private String resultObjectKey;

    @Setter
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ConversionStatus status = ConversionStatus.PENDING;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Setter
    @Column(updatable = true)
    private Instant completedAt;

    @Setter
    @Column(length = 2000)
    private String errorMessage;
}
