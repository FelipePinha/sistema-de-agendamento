package tech.pinha.agendamento.mapper;

import tech.pinha.agendamento.dto.CreateSchedulingRequest;
import tech.pinha.agendamento.dto.SchedulingResponse;
import tech.pinha.agendamento.dto.UpdateSchedulingRequest;
import tech.pinha.agendamento.model.Scheduling;
import tech.pinha.agendamento.model.SchedulingStatus;

import java.time.LocalDateTime;

public class SchedulingMapper {

    public static Scheduling toEntity(CreateSchedulingRequest request) {
        return Scheduling.builder()
                .title(request.title())
                .description(request.description())
                .start(request.start())
                .end(request.end())
                .user(request.user())
                .status(SchedulingStatus.AGENDADO)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    public static void merge(Scheduling model, UpdateSchedulingRequest request) {
        if(request.title() != null) {
            model.setTitle(request.title());
        }

        if(request.description() != null) {
            model.setDescription(request.description());
        }

        if(request.start() != null) {
            model.setStart(request.start());
        }

        if(request.end() != null) {
            model.setEnd(request.end());
        }
    }

    public static SchedulingResponse toResponse(Scheduling sch) {
        return new SchedulingResponse(
                sch.getId(),
                sch.getTitle(),
                sch.getDescription(),
                sch.getStart().toString(),
                sch.getEnd().toString(),
                sch.getStatus().toString(),
                sch.getUser(),
                sch.getCreatedAt().toString(),
                sch.getUpdatedAt().toString()
        );
    }
}
