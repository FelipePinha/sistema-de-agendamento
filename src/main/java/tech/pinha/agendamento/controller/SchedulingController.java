package tech.pinha.agendamento.controller;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.pinha.agendamento.dto.CreateSchedulingRequest;
import tech.pinha.agendamento.dto.SchedulingResponse;
import tech.pinha.agendamento.dto.UpdateSchedulingRequest;
import tech.pinha.agendamento.service.SchedulingService;

import java.util.UUID;

@RestController
@RequestMapping("/schedule")
public class SchedulingController {

    private final SchedulingService schedulingService;

    public SchedulingController(SchedulingService schedulingService) {
        this.schedulingService = schedulingService;
    }


    @PostMapping
    public ResponseEntity<SchedulingResponse> create(@Valid @RequestBody CreateSchedulingRequest request) {
        var response = schedulingService.create(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<Page<SchedulingResponse>> getAllSchedules(@PageableDefault(size = 10) Pageable pageable) {
        var schedules = schedulingService.getAllSchedules(pageable);
        return ResponseEntity.ok(schedules);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SchedulingResponse> schedulingById(@PathVariable UUID id) {
        var schedule = schedulingService.getSchedulingById(id);

        return ResponseEntity.ok(schedule);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SchedulingResponse> update(@PathVariable UUID id, @RequestBody UpdateSchedulingRequest request) {
        var schedule = schedulingService.update(id, request);

        return ResponseEntity.ok(schedule);
    }

    @PatchMapping("/{id}/conclude")
    public ResponseEntity<SchedulingResponse> conclude(@PathVariable UUID id) {
        var schedule = schedulingService.conclude(id);

        return ResponseEntity.ok(schedule);
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<SchedulingResponse> cancel(@PathVariable UUID id) {
        var schedule = schedulingService.cancel(id);

        return ResponseEntity.ok(schedule);
    }
}
