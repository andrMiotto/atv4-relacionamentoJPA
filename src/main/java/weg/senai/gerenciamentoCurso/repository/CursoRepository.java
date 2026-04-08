package weg.senai.gerenciamentoCurso.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import weg.senai.gerenciamentoCurso.model.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}
