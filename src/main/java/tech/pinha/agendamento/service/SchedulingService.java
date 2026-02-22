package tech.pinha.agendamento.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.pinha.agendamento.dto.CreateSchedulingRequest;
import tech.pinha.agendamento.dto.SchedulingResponse;
import tech.pinha.agendamento.dto.UpdateSchedulingRequest;
import tech.pinha.agendamento.exception.*;
import tech.pinha.agendamento.mapper.SchedulingMapper;
import tech.pinha.agendamento.model.Scheduling;
import tech.pinha.agendamento.model.SchedulingStatus;
import tech.pinha.agendamento.repository.SchedulingRepository;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class SchedulingService {

    private final SchedulingRepository schedulingRepository;

    public SchedulingService(
            SchedulingRepository schedulingRepository
    ) {
        this.schedulingRepository = schedulingRepository;
    }

    @Transactional
    public SchedulingResponse create(CreateSchedulingRequest request) {
        validateDateRange(request.start(), request.end());

        if(existsConflict(request.start(), request.end(), null, null)) {
            throw new DateNotAvailableException();
        }

        var scheduling = SchedulingMapper.toEntity(request);
        var newScheduling = schedulingRepository.save(scheduling);
        return SchedulingMapper.toResponse(newScheduling);
    }

    public Page<SchedulingResponse> getAllSchedules(Pageable pageable) {
        return schedulingRepository.findAll(pageable)
                .map(SchedulingMapper::toResponse);
    }

    public SchedulingResponse getSchedulingById(UUID id) {
        var schedule = schedulingRepository.findById(id)
                .orElseThrow(SchedulingNotFoundException::new);

        return SchedulingMapper.toResponse(schedule);
    }

    @Transactional
    public SchedulingResponse update(UUID id, UpdateSchedulingRequest request) {
        var schedule = schedulingRepository.findById(id)
                .orElseThrow(SchedulingNotFoundException::new);

        if(request.start() != null && request.end() != null) {
            validateDateRange(request.start(), request.end());
        }

        if(existsConflict(request.start(), request.end(), request.user(), id)) {
            throw new DateNotAvailableException();
        }

        SchedulingMapper.merge(schedule, request);

        var response = schedulingRepository.save(schedule);

        return SchedulingMapper.toResponse(response);
    }

    @Transactional
    public SchedulingResponse conclude(UUID id) {
        var schedule = schedulingRepository.findById(id)
                .orElseThrow(SchedulingNotFoundException::new);

        validateConclusion(schedule);
        validateStatusChange(schedule);

        schedule.setStatus(SchedulingStatus.CONCLUIDO);
        schedulingRepository.save(schedule);
        return SchedulingMapper.toResponse(schedule);
    }

    @Transactional
    public SchedulingResponse cancel(UUID id) {
        var schedule = schedulingRepository.findById(id)
                .orElseThrow(SchedulingNotFoundException::new);

        validateStatusChange(schedule);

        schedule.setStatus(SchedulingStatus.CANCELADO);
        schedulingRepository.save(schedule);
        return SchedulingMapper.toResponse(schedule);
    }

    private boolean existsConflict(LocalDateTime start, LocalDateTime end, String user, UUID ignoredId) {
        return schedulingRepository.findConflictingSchedule(
                start,
                end,
                user,
                ignoredId
        );
    }

    private void validateDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        if (startDate == null || endDate == null || startDate.isAfter(endDate)) {
            throw new InvalidDateRangeException();
        }
    }

    private void validateStatusChange(Scheduling schedule) {
        if(!schedule.getStatus().equals(SchedulingStatus.AGENDADO)) {
            throw new InvalidStatusChangeException();
        }
    }

    private void validateConclusion(Scheduling schedule) {
        if(!schedule.getEnd().isBefore(LocalDateTime.now())) {
            throw new SchedulingCompletionException();
        }
    }
}
