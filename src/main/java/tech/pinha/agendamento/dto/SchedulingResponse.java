package tech.pinha.agendamento.dto;

import java.util.UUID;

public record SchedulingResponse(
        UUID id,
        String title,
        String description,
        String start,
        String end,
        String status,
        String user,
        String createdAt,
        String updatedAt
) {
}
