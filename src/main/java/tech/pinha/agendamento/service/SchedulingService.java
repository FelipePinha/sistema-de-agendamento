package tech.pinha.agendamento.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.pinha.agendamento.dto.CreateSchedulingRequest;
import tech.pinha.agendamento.dto.SchedulingResponse;
import tech.pinha.agendamento.dto.UpdateSchedulingRequest;
import tech.pinha.agendamento.mapper.SchedulingMapper;
import tech.pinha.agendamento.repository.SchedulingRepository;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class SchedulingService {

    private final SchedulingRepository schedulingRepository;

    public SchedulingService(SchedulingRepository schedulingRepository) {
        this.schedulingRepository = schedulingRepository;
    }

    @Transactional
    public SchedulingResponse create(CreateSchedulingRequest request) {
        var isDateAvailable = schedulingRepository.isDateAvailable(request.start(), request.end());

        if(isDateAvailable.isPresent()) {
            throw new RuntimeException("Date is not available");
        }

        validateDateRange(request.start(), request.end());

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
                .orElseThrow(() -> new RuntimeException("Scheduling not found"));

        return SchedulingMapper.toResponse(schedule);
    }

    @Transactional
    public SchedulingResponse update(UUID id, UpdateSchedulingRequest request) {
        var schedule = schedulingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Scheduling not found"));

        SchedulingMapper.merge(schedule, request);

        validateDateRange(schedule.getStart(), schedule.getEnd());

        var response = schedulingRepository.save(schedule);

        return SchedulingMapper.toResponse(response);
    }

    private void validateDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        if (startDate == null || endDate == null || startDate.isAfter(endDate)) {
            throw new RuntimeException("Invalid date range: Start date cannot be after end date");
        }
    }
}
