package tech.pinha.agendamento.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

public class InvalidStatusChangeException extends SchedulingException {

    @Override
    public ProblemDetail toProblemDetail() {
        var pb = ProblemDetail.forStatus(HttpStatus.UNPROCESSABLE_ENTITY);

        pb.setTitle("Alteração de estado inválida");
        pb.setDetail("Não foi possível alterar o estado deste agendamento, pois já foi concluído ou cancelado");

        return pb;
    }
}
