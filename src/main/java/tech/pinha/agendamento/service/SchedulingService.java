package tech.pinha.agendamento.service;

import org.springframework.stereotype.Service;
import tech.pinha.agendamento.dto.CreateSchedulingRequest;
import tech.pinha.agendamento.dto.SchedulingResponse;
import tech.pinha.agendamento.mapper.SchedulingMapper;
import tech.pinha.agendamento.repository.SchedulingRepository;

@Service
public class SchedulingService {

    private final SchedulingRepository schedulingRepository;

    public SchedulingService(SchedulingRepository schedulingRepository) {
        this.schedulingRepository = schedulingRepository;
    }

    public SchedulingResponse create(CreateSchedulingRequest request) {
        var isDateAvailable = schedulingRepository.isDateAvailable(request.start(), request.end());

        if(isDateAvailable.isPresent()) {
            throw new RuntimeException("Date is not available");
        }

        var scheduling = SchedulingMapper.toEntity(request);

        scheduling.validateDates();

        var newScheduling = schedulingRepository.save(scheduling);
        return SchedulingMapper.toResponse(newScheduling);
    }
}
