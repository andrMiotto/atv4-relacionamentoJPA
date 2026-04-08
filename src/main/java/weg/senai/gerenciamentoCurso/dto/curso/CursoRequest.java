package weg.senai.gerenciamentoCurso.dto.curso;

import weg.senai.gerenciamentoCurso.model.Professor;

import java.util.List;

public record CursoRequest(

        String nome,
        String area,
        Long professorId
) {
}
