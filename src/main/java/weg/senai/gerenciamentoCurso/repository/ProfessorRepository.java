package weg.senai.gerenciamentoCurso.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import weg.senai.gerenciamentoCurso.model.Professor;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
}
