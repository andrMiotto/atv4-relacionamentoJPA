package weg.senai.gerenciamentoCurso.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import weg.senai.gerenciamentoCurso.dto.curso.CursoRequest;
import weg.senai.gerenciamentoCurso.dto.curso.CursoResponse;
import weg.senai.gerenciamentoCurso.model.Curso;
@Component
@RequiredArgsConstructor
public class CursoMapper {


    private final ProfessorMapper professorMapper;

    public Curso toEntity(CursoRequest cursoRequest) {
        return new Curso(cursoRequest.nome(), cursoRequest.area());
    }


    public CursoResponse toResponse(Curso curso) {
        return new CursoResponse(
                curso.getId(),
                curso.getNome(),
                curso.getArea(),
                professorMapper.toResponse(curso.getProfessor())
        );
    }

}
