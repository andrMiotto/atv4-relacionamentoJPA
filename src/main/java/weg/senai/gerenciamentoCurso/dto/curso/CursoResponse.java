package weg.senai.gerenciamentoCurso.dto.curso;

import weg.senai.gerenciamentoCurso.dto.professor.ProfessorResponse;
import weg.senai.gerenciamentoCurso.model.Professor;

import java.util.List;

public record CursoResponse(

        Long id,
        String nome,
        String area,
        ProfessorResponse professor

) {
}
