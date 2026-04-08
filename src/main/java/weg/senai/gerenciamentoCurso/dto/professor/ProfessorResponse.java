package weg.senai.gerenciamentoCurso.dto.professor;

import weg.senai.gerenciamentoCurso.model.Curso;

import java.util.List;

public record ProfessorResponse(

        long id,
        String nome,
        int idade,
        String especializacao

) {

}
