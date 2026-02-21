package tech.pinha.agendamento.exception;

import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(SchedulingException.class)
    public ProblemDetail handleSchedulingException(SchedulingException e) {
        return e.toProblemDetail();
    }
}
