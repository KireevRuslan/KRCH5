package org.example.fileconversionservice.repository;

import org.example.fileconversionservice.entity.ConversionTask;
import org.example.fileconversionservice.status.ConversionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ConversionTaskRepository extends JpaRepository<ConversionTask, UUID> {
    List<ConversionTask> findTop10ByStatusOrderByCreatedAtAsc(ConversionStatus status);
}
