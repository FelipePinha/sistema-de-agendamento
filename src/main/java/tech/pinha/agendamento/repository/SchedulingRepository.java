package tech.pinha.agendamento.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tech.pinha.agendamento.model.Scheduling;

import java.time.LocalDateTime;
import java.util.UUID;

public interface SchedulingRepository extends JpaRepository<Scheduling, UUID> {

    @Query("""
            SELECT
            CASE WHEN COUNT(s) > 0 THEN true ELSE false END
            FROM Scheduling s
            WHERE (s.start < :start AND s.end > :end)
            AND s.status = 'AGENDADO'
            AND (:user IS NULL OR s.user = :user)
            AND (:ignoredId IS NULL OR s.id <> :ignoredId)
           """)
    Boolean findConflictingSchedule(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end,
            @Param("user") String user,
            @Param("ignoredId") UUID IgnoredId
    );
}
