package br.com.dev.todoappbackend.core.application.dto;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class TodoDto implements Serializable {
    private UUID id;
    private String title;
    private String description;
    private Boolean isDone;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String username;
    private UUID userId;
}
