package weg.senai.gerenciamentoCurso.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import weg.senai.gerenciamentoCurso.dto.professor.ProfessorRequest;
import weg.senai.gerenciamentoCurso.dto.professor.ProfessorResponse;
import weg.senai.gerenciamentoCurso.service.ProfessorService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/professor")
public class ProfessorController {


    private final ProfessorService professorService;

    @PostMapping("/register")
    public ResponseEntity<ProfessorResponse> create(@RequestBody ProfessorRequest professorRequest) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(professorService.create(professorRequest));

    }

    @GetMapping("/list")
    public ResponseEntity<List<ProfessorResponse>> listAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(professorService.listAll());

    }


    @GetMapping("/list/{id}")
    public ResponseEntity<ProfessorResponse> listId(@PathVariable("id") Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(professorService.findById(id));

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ProfessorResponse> update(@PathVariable("id") long id, @RequestBody ProfessorRequest professorRequest) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(professorService.update(id, professorRequest));

    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        professorService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
