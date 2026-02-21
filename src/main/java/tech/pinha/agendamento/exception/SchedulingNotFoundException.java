package tech.pinha.agendamento.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

public class SchedulingNotFoundException extends SchedulingException {

    @Override
    public ProblemDetail toProblemDetail() {
        var pb = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
        pb.setTitle("Scheduling Not Found");
        pb.setDetail("The scheduling with the given ID was not found.");
        return pb;
    }
}
