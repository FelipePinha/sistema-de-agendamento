package tech.pinha.agendamento.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

public class InvalidDateRangeException extends SchedulingException {

    @Override
    public ProblemDetail toProblemDetail() {
        var pb = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        pb.setTitle("Invalid Date Range");
        pb.setDetail("Start date cannot be after end date.");
        return pb;
    }
}
