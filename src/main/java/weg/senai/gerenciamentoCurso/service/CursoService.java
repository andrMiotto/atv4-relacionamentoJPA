package weg.senai.gerenciamentoCurso.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import weg.senai.gerenciamentoCurso.dto.curso.CursoRequest;
import weg.senai.gerenciamentoCurso.dto.curso.CursoResponse;
import weg.senai.gerenciamentoCurso.mapper.CursoMapper;
import weg.senai.gerenciamentoCurso.model.Curso;
import weg.senai.gerenciamentoCurso.model.Professor;
import weg.senai.gerenciamentoCurso.repository.CursoRepository;
import weg.senai.gerenciamentoCurso.repository.ProfessorRepository;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class CursoService {

    private final CursoRepository cursoRepository;
    private final CursoMapper cursoMapper;
    private final ProfessorRepository professorRepository;

    public CursoResponse create(CursoRequest cursoRequest) {
        Professor professor = professorRepository.findById(cursoRequest.professorId())
                .orElseThrow(() -> new RuntimeException("Professor não encontrado"));

        Curso curso = cursoMapper.toEntity(cursoRequest);
        curso.setProfessor(professor);

        Curso cursoSalvo = cursoRepository.save(curso);
        return cursoMapper.toResponse(cursoSalvo);
    }

    public List<CursoResponse> listAll() {
        if (cursoRepository.findAll().isEmpty()) {
            throw new RuntimeException("Nao existe nenhum curso cadastrado");
        } else {
            List<Curso> cursos = cursoRepository.findAll();
            List<CursoResponse> dtos = new ArrayList<>();
            for (Curso curso : cursos) {
                dtos.add(cursoMapper.toResponse(curso));
            }
            return dtos;
        }
    }

    public CursoResponse findById(Long id) {
        if (cursoRepository.findById(id).isEmpty()) {
            throw new RuntimeException("Nao existe nenhum curso com esse id");
        } else {
            Curso curso = cursoRepository.findById(id).orElseThrow();
            return cursoMapper.toResponse(curso);
        }
    }

    public CursoResponse update(Long id, CursoRequest cursoRequest) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Não existe nenhum curso com este id"));
        curso.setNome(cursoRequest.nome());
        curso.setArea(cursoRequest.area());
        Curso cursoSalvo = cursoRepository.save(curso);
        return cursoMapper.toResponse(cursoSalvo);
    }

    public void delete(Long id) {
        if (cursoRepository.existsById(id)) {
            cursoRepository.deleteById(id);
        } else {
            throw new RuntimeException("Este curso não existe");
        }
    }
}