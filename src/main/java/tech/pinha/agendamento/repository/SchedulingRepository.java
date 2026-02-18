package tech.pinha.agendamento.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tech.pinha.agendamento.model.Scheduling;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

public interface SchedulingRepository extends JpaRepository<Scheduling, UUID> {

    @Query("""
            SELECT s FROM Scheduling s 
            WHERE s.start < :start AND s.end > :end
            AND s.status = 'AGENDADO'
            """)
    Optional<Scheduling> isDateAvailable(LocalDateTime start, LocalDateTime end);
}
