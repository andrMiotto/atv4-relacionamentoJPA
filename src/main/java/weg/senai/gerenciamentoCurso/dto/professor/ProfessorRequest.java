package weg.senai.gerenciamentoCurso.dto.professor;

public record ProfessorRequest(

        String nome,
        int idade,
        String especializacao

) {
}
