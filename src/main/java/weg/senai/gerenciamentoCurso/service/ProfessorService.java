package weg.senai.gerenciamentoCurso.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import weg.senai.gerenciamentoCurso.dto.professor.ProfessorRequest;
import weg.senai.gerenciamentoCurso.dto.professor.ProfessorResponse;
import weg.senai.gerenciamentoCurso.mapper.ProfessorMapper;
import weg.senai.gerenciamentoCurso.model.Professor;
import weg.senai.gerenciamentoCurso.repository.ProfessorRepository;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ProfessorService {
    private final ProfessorRepository professorRepository;

    private final ProfessorMapper professorMapper;


    public ProfessorResponse create(ProfessorRequest professorRequest) {

        Professor professor = professorMapper.toEntity(professorRequest);

        Professor professorSalvo = professorRepository.save(professor);

        ProfessorResponse professorResponse = professorMapper.toResponse(professorSalvo);

        return professorResponse;
    }

    public List<ProfessorResponse> listAll() {

        if (professorRepository.findAll().isEmpty()) {
            throw new RuntimeException("Nao existe nenhum professor cadastrado");
        } else {
            List<Professor> professores = professorRepository.findAll();
            List<ProfessorResponse> dtos = new ArrayList<>();


            for (Professor professor : professores) {
                dtos.add(professorMapper.toResponse(professor));
            }
            return dtos;

        }

    }

    public ProfessorResponse findById(Long id) {
        if (professorRepository.findById(id).isEmpty()) {
            throw new RuntimeException("Nao existe nenhum professor com esse id");
        } else {
            Professor professor = professorRepository.findById(id).orElseThrow();
            ProfessorResponse professorResponse = professorMapper.toResponse(professor);

            return professorResponse;
        }

    }

    public ProfessorResponse update(Long id, ProfessorRequest professorRequest) {

        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Não existe nenhum professor com este id"));
        professor.setNome(professorRequest.nome());

        professor.setIdade(professorRequest.idade());

        professor.setEspecializacao(professorRequest.especializacao());

        Professor professorSalvo = professorRepository.save(professor);


        return professorMapper.toResponse(professorSalvo);


    }

    public void delete(Long id) {

        if (professorRepository.existsById(id)) {
            professorRepository.deleteById(id);

        } else {
            throw new RuntimeException("Este professor não existe");
        }

    }




}
