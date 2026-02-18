package tech.pinha.agendamento.dto;

import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record UpdateSchedulingRequest(
        @Size(max = 120)
        String title,

        @Size(max = 4000)
        String description,

        LocalDateTime start,
        LocalDateTime end
) {
}
