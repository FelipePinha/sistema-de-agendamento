package tech.pinha.agendamento.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

public class SchedulingCompletionException extends SchedulingException {

    @Override
    public ProblemDetail toProblemDetail() {
        var pb = ProblemDetail.forStatus(HttpStatus.UNPROCESSABLE_ENTITY);

        pb.setTitle("Não foi possível concluir o agendamento");
        pb.setDetail("Este agendamento não alcançou a data final para que seja concluído.");

        return pb;
    }
}
