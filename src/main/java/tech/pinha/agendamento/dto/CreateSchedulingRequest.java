package tech.pinha.agendamento.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record CreateSchedulingRequest(
       @NotBlank
       @Size(max = 120)
       String title,

       @Size(max = 4000)
       String description,

       @NotNull
       LocalDateTime start,

       @NotNull
       LocalDateTime end,

       @NotBlank
       @Size(max = 80)
       String user
) {
}
