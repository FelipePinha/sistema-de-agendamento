package tech.pinha.agendamento.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tech.pinha.agendamento.dto.CreateSchedulingRequest;
import tech.pinha.agendamento.dto.SchedulingResponse;
import tech.pinha.agendamento.service.SchedulingService;

@RestController
public class SchedulingController {

    private final SchedulingService schedulingService;

    public SchedulingController(SchedulingService schedulingService) {
        this.schedulingService = schedulingService;
    }

    @PostMapping("/schedule")
    public ResponseEntity<SchedulingResponse> create(@Valid @RequestBody CreateSchedulingRequest request) {
        var response = schedulingService.create(request);

        return ResponseEntity.ok(response);
    }
}
