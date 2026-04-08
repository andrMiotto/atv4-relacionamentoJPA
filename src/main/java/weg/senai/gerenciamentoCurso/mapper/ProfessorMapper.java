package weg.senai.gerenciamentoCurso.mapper;

import org.springframework.stereotype.Component;
import weg.senai.gerenciamentoCurso.dto.professor.ProfessorRequest;
import weg.senai.gerenciamentoCurso.dto.professor.ProfessorResponse;
import weg.senai.gerenciamentoCurso.model.Professor;
@Component
public class ProfessorMapper {

    public Professor toEntity(ProfessorRequest professorRequest) {
        return new Professor(professorRequest.nome(), professorRequest.idade(), professorRequest.especializacao());
    }

    public ProfessorResponse toResponse(Professor professor) {
        return new ProfessorResponse(
                professor.getId(),
                professor.getNome(),
                professor.getIdade(),
                professor.getEspecializacao()
        );
    }
}