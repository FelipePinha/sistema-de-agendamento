package tech.pinha.agendamento.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

public class DateNotAvailableException extends SchedulingException {

    @Override
    public ProblemDetail toProblemDetail() {
        var pb = ProblemDetail.forStatus(HttpStatus.CONFLICT);
        pb.setTitle("Date Not Available");
        pb.setDetail("The selected date range is not available for scheduling.");
        return pb;
    }
}
